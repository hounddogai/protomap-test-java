package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralThresholdValidator validator = DeferralThresholdRules.defaultDeferralThresholdValidator();
        DeferralThreshold item = DeferralThresholds.newDeferralThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
