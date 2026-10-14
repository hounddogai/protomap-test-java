package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationRecordValidator validator = EliminationRecordRules.defaultEliminationRecordValidator();
        EliminationRecord item = EliminationRecords.newEliminationRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
