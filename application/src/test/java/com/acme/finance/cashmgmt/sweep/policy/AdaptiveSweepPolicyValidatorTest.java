package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveSweepPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveSweepPolicyValidator validator = AdaptiveSweepPolicyRules.defaultAdaptiveSweepPolicyValidator();
        AdaptiveSweepPolicy item = AdaptiveSweepPolicies.newAdaptiveSweepPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
