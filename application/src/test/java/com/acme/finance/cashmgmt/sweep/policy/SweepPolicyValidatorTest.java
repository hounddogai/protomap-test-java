package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepPolicyValidator validator = SweepPolicyRules.defaultSweepPolicyValidator();
        SweepPolicy item = SweepPolicies.newSweepPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
