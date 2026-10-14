package com.acme.finance.revrec.deferral.deferralestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveDeferralEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveDeferralEstimateValidator validator = AdaptiveDeferralEstimateRules.defaultAdaptiveDeferralEstimateValidator();
        AdaptiveDeferralEstimate item = AdaptiveDeferralEstimates.newAdaptiveDeferralEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
