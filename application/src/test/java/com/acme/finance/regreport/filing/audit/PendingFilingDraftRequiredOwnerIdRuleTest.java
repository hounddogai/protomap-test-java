package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFilingDraftRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        PendingFilingDraftRequiredOwnerIdRule rule = new PendingFilingDraftRequiredOwnerIdRule("pending filing draft needs an entry");
        PendingFilingDraft item = PendingFilingDrafts.newPendingFilingDraft("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
