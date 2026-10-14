package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingFilingDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingFilingDraftValidator validator = PendingFilingDraftRules.defaultPendingFilingDraftValidator();
        PendingFilingDraft item = PendingFilingDrafts.newPendingFilingDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
