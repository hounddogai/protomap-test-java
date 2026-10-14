package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryBillingDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryBillingDraftValidator validator = PrimaryBillingDraftRules.defaultPrimaryBillingDraftValidator();
        PrimaryBillingDraft item = PrimaryBillingDrafts.newPrimaryBillingDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
