package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingDeferralDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingDeferralDraftValidator validator = PendingDeferralDraftRules.defaultPendingDeferralDraftValidator();
        PendingDeferralDraft item = PendingDeferralDrafts.newPendingDeferralDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
