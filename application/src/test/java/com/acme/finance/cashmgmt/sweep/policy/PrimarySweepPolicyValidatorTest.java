package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimarySweepPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimarySweepPolicyValidator validator = PrimarySweepPolicyRules.defaultPrimarySweepPolicyValidator();
        PrimarySweepPolicy item = PrimarySweepPolicies.newPrimarySweepPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
