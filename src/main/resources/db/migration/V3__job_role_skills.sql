CREATE TABLE job_role_skills (
    job_role_id INT,
    skill_id INT,
    weight INT NOT NULL,
    PRIMARY KEY (job_role_id, skill_id),
    FOREIGN KEY (job_role_id) REFERENCES job_roles(id),
    FOREIGN KEY (skill_id) REFERENCES skills(id)
);
