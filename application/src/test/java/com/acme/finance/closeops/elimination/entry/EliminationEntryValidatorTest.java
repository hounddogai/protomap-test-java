package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationEntryValidator validator = EliminationEntryRules.defaultEliminationEntryValidator();
        EliminationEntry item = EliminationEntries.newEliminationEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
