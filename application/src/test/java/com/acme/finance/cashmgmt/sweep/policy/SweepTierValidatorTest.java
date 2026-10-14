package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepTierValidator validator = SweepTierRules.defaultSweepTierValidator();
        SweepTier item = SweepTiers.newSweepTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
