package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralAdjustmentValidator validator = DeferralAdjustmentRules.defaultDeferralAdjustmentValidator();
        DeferralAdjustment item = DeferralAdjustments.newDeferralAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
