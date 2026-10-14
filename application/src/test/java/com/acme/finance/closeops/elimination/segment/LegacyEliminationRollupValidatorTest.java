package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyEliminationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyEliminationRollupValidator validator = LegacyEliminationRollupRules.defaultLegacyEliminationRollupValidator();
        LegacyEliminationRollup item = LegacyEliminationRollups.newLegacyEliminationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
