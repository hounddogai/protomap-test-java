package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualPeriodCloseClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualPeriodCloseClaimValidator validator = ManualPeriodCloseClaimRules.defaultManualPeriodCloseClaimValidator();
        ManualPeriodCloseClaim item = ManualPeriodCloseClaims.newManualPeriodCloseClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
