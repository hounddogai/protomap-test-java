package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCapitalCallDraftMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        PendingCapitalCallDraftMaximumRangeRule rule = new PendingCapitalCallDraftMaximumRangeRule(6.7, 3182.9);
        PendingCapitalCallDraft item = PendingCapitalCallDrafts.newPendingCapitalCallDraft("x", "y");
        item.setMaximum(3184.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
