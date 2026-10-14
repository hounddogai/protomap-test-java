package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFilingDraftRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PendingFilingDraftRequiredLabelRule rule = new PendingFilingDraftRequiredLabelRule("pending filing draft needs an entry");
        PendingFilingDraft item = PendingFilingDrafts.newPendingFilingDraft("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
