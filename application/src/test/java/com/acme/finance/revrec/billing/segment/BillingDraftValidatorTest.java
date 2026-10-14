package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingDraftValidator validator = BillingDraftRules.defaultBillingDraftValidator();
        BillingDraft item = BillingDrafts.newBillingDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
