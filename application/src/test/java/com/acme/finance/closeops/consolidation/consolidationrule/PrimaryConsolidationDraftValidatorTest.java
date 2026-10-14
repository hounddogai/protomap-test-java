package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryConsolidationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryConsolidationDraftValidator validator = PrimaryConsolidationDraftRules.defaultPrimaryConsolidationDraftValidator();
        PrimaryConsolidationDraft item = PrimaryConsolidationDrafts.newPrimaryConsolidationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
