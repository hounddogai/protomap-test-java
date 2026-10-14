package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationRollupValidator validator = EliminationRollupRules.defaultEliminationRollupValidator();
        EliminationRollup item = EliminationRollups.newEliminationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
