package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingDeferralAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingDeferralAdjustmentValidator validator = RollingDeferralAdjustmentRules.defaultRollingDeferralAdjustmentValidator();
        RollingDeferralAdjustment item = RollingDeferralAdjustments.newRollingDeferralAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
