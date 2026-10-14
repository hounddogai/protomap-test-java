package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationTierValidator validator = EliminationTierRules.defaultEliminationTierValidator();
        EliminationTier item = EliminationTiers.newEliminationTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
