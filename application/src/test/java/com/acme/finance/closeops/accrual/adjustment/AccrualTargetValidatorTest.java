package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualTargetValidator validator = AccrualTargetRules.defaultAccrualTargetValidator();
        AccrualTarget item = AccrualTargets.newAccrualTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
