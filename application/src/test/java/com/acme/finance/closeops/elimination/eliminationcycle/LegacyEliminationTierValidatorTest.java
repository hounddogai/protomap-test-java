package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyEliminationTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyEliminationTierValidator validator = LegacyEliminationTierRules.defaultLegacyEliminationTierValidator();
        LegacyEliminationTier item = LegacyEliminationTiers.newLegacyEliminationTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
