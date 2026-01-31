CREATE TABLE skill_keywords (
    id INT AUTO_INCREMENT PRIMARY KEY,
    skill_id INT,
    keyword VARCHAR(100) NOT NULL,
    FOREIGN KEY (skill_id) REFERENCES skills(id)
);
