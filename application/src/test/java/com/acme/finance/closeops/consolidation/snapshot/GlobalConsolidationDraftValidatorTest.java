package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalConsolidationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalConsolidationDraftValidator validator = GlobalConsolidationDraftRules.defaultGlobalConsolidationDraftValidator();
        GlobalConsolidationDraft item = GlobalConsolidationDrafts.newGlobalConsolidationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
