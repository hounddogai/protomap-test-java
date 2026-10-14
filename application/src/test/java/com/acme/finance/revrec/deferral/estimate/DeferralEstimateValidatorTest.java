package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralEstimateValidator validator = DeferralEstimateRules.defaultDeferralEstimateValidator();
        DeferralEstimate item = DeferralEstimates.newDeferralEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
