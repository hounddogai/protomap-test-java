package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCapitalCallDraftInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        DefaultCapitalCallDraftInterestRateRangeRule rule = new DefaultCapitalCallDraftInterestRateRangeRule(5.7, 4371.1);
        DefaultCapitalCallDraft item = DefaultCapitalCallDrafts.newDefaultCapitalCallDraft("x", "y");
        item.setInterestRate(4372.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
