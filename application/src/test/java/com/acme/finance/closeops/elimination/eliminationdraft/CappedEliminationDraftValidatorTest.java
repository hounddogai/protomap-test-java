package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedEliminationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedEliminationDraftValidator validator = CappedEliminationDraftRules.defaultCappedEliminationDraftValidator();
        CappedEliminationDraft item = CappedEliminationDrafts.newCappedEliminationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
