package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFilingDraftChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        PendingFilingDraftChannelLengthRule rule = new PendingFilingDraftChannelLengthRule(120);
        PendingFilingDraft item = PendingFilingDrafts.newPendingFilingDraft("x", "y");
        item.setChannel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
