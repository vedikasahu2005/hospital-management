INSERT INTO patient (name, gender, birth_date, email, blood_group)
VALUES
('Amit Sharma', 'Male', '1998-03-10', 'amit@gmail.com', 'A_POSITIVE'),
('Riya Gupta', 'Female', '2001-07-22', 'riya@gmail.com', 'O_NEGATIVE'),
('Rahul Verma', 'Male', '1995-11-18', 'rahul@gmail.com', 'B_POSITIVE'),
('Neha Singh', 'Female', '2000-02-25', 'neha@gmail.com', 'AB_POSITIVE'),
('Karan Patel', 'Male', '1997-09-05', 'karan@gmail.com', 'O_POSITIVE')
ON CONFLICT (email) DO NOTHING;