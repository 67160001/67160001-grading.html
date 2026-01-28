function validateScore(score) {
  if (score === "" || score === null || score === undefined) {
    return false;
  }

  const num = Number(score);

  if (isNaN(num)) {
    return false;
  }

  if (num < 0 || num > 100) {
    return false;
  }

  return true;
}

function calculateScore(midterm, final, assignment) {
  const totalScore =
    (midterm * 0.2) +
    (final * 0.5) +
    (assignment * 0.3);

  return totalScore;
}

function getGrade(score) {
  if (score >= 80 && score <= 100) {
    return "A";
  } else if (score >= 70) {
    return "B";
  } else if (score >= 60) {
    return "C";
  } else if (score >= 50) {
    return "D";
  } else {
    return "F";
  }
}

function saveToStorage(data) {
  let studentData = localStorage.getItem("studentData");

  if (studentData) {
    studentData = JSON.parse(studentData);
  } else {
    studentData = [];
  }

  studentData.push(data);

  localStorage.setItem("studentData", JSON.stringify(studentData));
}

function loadFromStorage() {
  const studentData = localStorage.getItem("studentData");

  if (studentData) {
    return JSON.parse(studentData);
  } else {
    return null;
  }
}