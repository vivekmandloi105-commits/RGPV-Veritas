import { useState } from 'react';

const initialRequest = {
  documentType: 'marksheet',
  studentRollNo: '0105CS201401',
  fakeFlag: false,
};

function App() {
  const [request, setRequest] = useState(initialRequest);
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const handleInputChange = (event) => {
    const { name, value, type, checked } = event.target;
    setRequest((prev) => ({
      ...prev,
      [name]: type === 'checkbox' ? checked : value,
    }));
  };

  const checkDocument = async () => {
    setLoading(true);
    setError('');

    try {
      const response = await fetch('http://localhost:9090/api/verify', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(request),
      });

      if (!response.ok) {
        throw new Error('Verification service failed');
      }

      const data = await response.json();
      setResult(data);
    } catch (err) {
      setError('Unable to reach backend. Start the Spring Boot server first.');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const demoOriginal = () => {
    setRequest({
      documentType: 'marksheet',
      studentRollNo: '0105CS201401',
      fakeFlag: false,
    });
    setResult(null);
  };

  const demoFake = () => {
    setRequest({
      documentType: 'marksheet',
      studentRollNo: '0105ME201402',
      fakeFlag: true,
    });
    setResult(null);
  };

  return (
    <div className="app-shell">
      <header className="topbar">
        <div>
          <p className="eyebrow">RGPV VERITAS</p>
          <h1>AI Based Fake Degree & Marksheet Detection System</h1>
        </div>
      </header>

      <main className="dashboard">
        <section className="panel controls-panel">
          <div className="panel-header">
            <h2>Verification Center</h2>
          </div>

          <label>
            Document Type
            <select name="documentType" value={request.documentType} onChange={handleInputChange}>
              <option value="marksheet">Marksheet</option>
              <option value="degree">Degree</option>
              <option value="transcript">Transcript</option>
            </select>
          </label>

          <label>
            Student Roll Number
            <input
              name="studentRollNo"
              type="text"
              value={request.studentRollNo}
              onChange={handleInputChange}
              placeholder="0105CS201401"
            />
          </label>

          <label className="checkbox-row">
            <input
              name="fakeFlag"
              type="checkbox"
              checked={request.fakeFlag}
              onChange={handleInputChange}
            />
            Flag as fake sample for demo
          </label>

          <div className="button-row">
            <button className="primary" onClick={checkDocument} disabled={loading}>
              {loading ? 'Scanning...' : 'Verify Document'}
            </button>
            <button className="secondary" onClick={demoOriginal}>Original Demo</button>
            <button className="secondary danger" onClick={demoFake}>Fake Demo</button>
          </div>

          {error && <div className="error-box">{error}</div>}
        </section>

        <section className="panel result-panel">
          <div className="panel-header">
            <h2>Document Analysis</h2>
          </div>

          {!result ? (
            <div className="empty-result">
              <div className="empty-badge">Awaiting upload</div>
              <p>Upload a marksheet or degree to run the 3-level forensic analysis.</p>
            </div>
          ) : (
            <>
              <div className={`status-banner ${result.status === 'verified' ? 'verified' : 'fake'}`}>
                {result.status === 'verified' ? '✅ 100% Original, Blockchain Verified' : '⚠️ 92% Fake - Font Mismatch + Seal Tampered'}
              </div>

              <div className="score-grid">
                <div>
                  <p className="score-label">Authenticity Score</p>
                  <p className="score-value">{result.authenticityScore.toFixed(1)}%</p>
                </div>
                <div>
                  <p className="score-label">Blockchain</p>
                  <p className="score-value small">{result.blockchainHash}</p>
                </div>
              </div>

              <div className="logic-box">
                <h3>3-Level Logic</h3>
                {result.checks.map((item) => (
                  <div key={item.name} className="check-item">
                    <div className="check-head">
                      <span>{item.name}</span>
                      <span className={`chip ${item.status.toLowerCase()}`}>{item.status}</span>
                    </div>
                    <p>{item.details}</p>
                  </div>
                ))}
              </div>
            </>
          )}
        </section>
      </main>
    </div>
  );
}

export default App;
