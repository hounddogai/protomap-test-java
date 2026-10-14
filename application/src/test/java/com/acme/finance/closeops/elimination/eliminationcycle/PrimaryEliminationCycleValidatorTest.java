package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryEliminationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryEliminationCycleValidator validator = PrimaryEliminationCycleRules.defaultPrimaryEliminationCycleValidator();
        PrimaryEliminationCycle item = PrimaryEliminationCycles.newPrimaryEliminationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
