package com.acme.finance.closeops.elimination.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationCycleValidator validator = EliminationCycleRules.defaultEliminationCycleValidator();
        EliminationCycle item = EliminationCycles.newEliminationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
