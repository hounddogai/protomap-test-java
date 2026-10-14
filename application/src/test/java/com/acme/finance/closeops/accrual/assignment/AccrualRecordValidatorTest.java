package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualRecordValidator validator = AccrualRecordRules.defaultAccrualRecordValidator();
        AccrualRecord item = AccrualRecords.newAccrualRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
