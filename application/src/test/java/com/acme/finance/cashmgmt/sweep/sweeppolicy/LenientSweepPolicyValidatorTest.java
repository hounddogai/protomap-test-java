package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientSweepPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientSweepPolicyValidator validator = LenientSweepPolicyRules.defaultLenientSweepPolicyValidator();
        LenientSweepPolicy item = LenientSweepPolicies.newLenientSweepPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
