package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFilingDraftRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        PendingFilingDraftRequiredChannelRule rule = new PendingFilingDraftRequiredChannelRule("pending filing draft needs a value");
        PendingFilingDraft item = PendingFilingDrafts.newPendingFilingDraft("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
