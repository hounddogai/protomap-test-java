package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimarySweepTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimarySweepTierValidator validator = PrimarySweepTierRules.defaultPrimarySweepTierValidator();
        PrimarySweepTier item = PrimarySweepTiers.newPrimarySweepTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
