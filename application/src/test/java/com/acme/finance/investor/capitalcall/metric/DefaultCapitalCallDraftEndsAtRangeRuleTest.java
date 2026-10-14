package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCapitalCallDraftEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        DefaultCapitalCallDraftEndsAtRangeRule rule = new DefaultCapitalCallDraftEndsAtRangeRule(80, 255);
        DefaultCapitalCallDraft item = DefaultCapitalCallDrafts.newDefaultCapitalCallDraft("x", "y");
        item.setEndsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
