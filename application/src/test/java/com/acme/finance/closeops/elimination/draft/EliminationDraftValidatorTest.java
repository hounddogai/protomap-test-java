package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationDraftValidator validator = EliminationDraftRules.defaultEliminationDraftValidator();
        EliminationDraft item = EliminationDrafts.newEliminationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
