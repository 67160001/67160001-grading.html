function validateScore(score) {
  // ไม่ให้ค่าว่าง (null, undefined, หรือ string ว่าง)
  if (score === "" || score === null || score === undefined) {
    return false;
  }

  // แปลงค่าเป็นตัวเลข
  const num = Number(score);

  // ต้องไม่เป็น NaN
  if (isNaN(num)) {
    return false;
  }

  // ต้องอยู่ในช่วง 0 - 100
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
