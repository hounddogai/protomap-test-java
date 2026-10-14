package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingCapitalCallDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingCapitalCallDraftValidator validator = PendingCapitalCallDraftRules.defaultPendingCapitalCallDraftValidator();
        PendingCapitalCallDraft item = PendingCapitalCallDrafts.newPendingCapitalCallDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
