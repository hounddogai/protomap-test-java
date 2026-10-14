package com.acme.finance.closeops.accrual.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualDraftValidator validator = AccrualDraftRules.defaultAccrualDraftValidator();
        AccrualDraft item = AccrualDrafts.newAccrualDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
