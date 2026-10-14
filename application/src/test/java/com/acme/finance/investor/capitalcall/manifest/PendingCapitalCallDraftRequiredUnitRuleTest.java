package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCapitalCallDraftRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        PendingCapitalCallDraftRequiredUnitRule rule = new PendingCapitalCallDraftRequiredUnitRule("pending capital call draft needs a value");
        PendingCapitalCallDraft item = PendingCapitalCallDrafts.newPendingCapitalCallDraft("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
