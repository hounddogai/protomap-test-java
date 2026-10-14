package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDeferralDraftDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        PendingDeferralDraftDescriptionLengthRule rule = new PendingDeferralDraftDescriptionLengthRule(80);
        PendingDeferralDraft item = PendingDeferralDrafts.newPendingDeferralDraft("x", "y");
        item.setDescription("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
