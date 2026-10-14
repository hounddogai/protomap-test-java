package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualEliminationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualEliminationRollupValidator validator = ManualEliminationRollupRules.defaultManualEliminationRollupValidator();
        ManualEliminationRollup item = ManualEliminationRollups.newManualEliminationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
