# RGPV VERITAS - AI Based Fake Degree & Marksheet Detection System

## Project Title
RGPV VERITAS - AI Based Fake Degree & Marksheet Detection System

## Real Problem Statement
MP me RGPV ki 5000+ fake degree har saal pakdi jaati hain. Police manual check karti hai - QR scan karo, website pe roll number dalo. Lekin ab scammer QR bhi copy kar lete hain. HOD ko ye problem real me face hoti hai placement ke time.

Is system ka kaam 3-level logic ke through hota hai:

1. Document Forensic Logic
   - AI document patterns ko compare karta hai.
   - Official marksheet me Rajiv Gandhi font, seal colour, signature pattern ka standard match hota hai.
   - Fake document me font mismatch, seal tampering aur signature anomalies detect hote hain.

2. QR & Data Mismatch Logic
   - QR scan se nikla roll number system ke stored records ke against match hota hai.
   - Agar scammer ne other student ka QR lagaya hai, to mismatch detect hota hai.

3. Blockchain Proof
   - College ke document ka digital fingerprint SHA-256 ke roop me stored hota hai.
   - Company ko sirf marksheet upload karni hoti hai aur system verify karta hai ki document blockchain ke against valid hai.

## Tech Stack
- Backend: Java, Spring Boot
- Frontend: React + Vite
- Validation Logic: Java-based verification engine simulating AI forensic checks
- Security: CORS configuration and REST API endpoints

## Demo Behavior
- Original marksheet: Green status with "100% Original, Blockchain Verified"
- Fake marksheet: Red alert with "92% Fake - Font Mismatch + Seal Tampered"

## How to Run
1. Backend:
   cd backend
   mvn spring-boot:run
2. Frontend:
   cd frontend
   npm install
   npm run dev -- --host 0.0.0.0
3. Open browser at http://localhost:5173

## Notes
This project is a working demo and codebase created to represent the problem statement, UI, and verification flow for RGPV fake degree detection.
