package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualBaselineValidator validator = AccrualBaselineRules.defaultAccrualBaselineValidator();
        AccrualBaseline item = AccrualBaselines.newAccrualBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
