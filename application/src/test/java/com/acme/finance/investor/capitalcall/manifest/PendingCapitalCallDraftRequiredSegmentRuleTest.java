package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCapitalCallDraftRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        PendingCapitalCallDraftRequiredSegmentRule rule = new PendingCapitalCallDraftRequiredSegmentRule("pending capital call draft needs a value");
        PendingCapitalCallDraft item = PendingCapitalCallDrafts.newPendingCapitalCallDraft("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
