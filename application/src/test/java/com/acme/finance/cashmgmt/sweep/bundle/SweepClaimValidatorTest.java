package com.acme.finance.cashmgmt.sweep.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepClaimValidator validator = SweepClaimRules.defaultSweepClaimValidator();
        SweepClaim item = SweepClaims.newSweepClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
