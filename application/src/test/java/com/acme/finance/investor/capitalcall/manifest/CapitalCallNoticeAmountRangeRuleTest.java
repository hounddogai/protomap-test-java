package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallNoticeAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        CapitalCallNoticeAmountRangeRule rule = new CapitalCallNoticeAmountRangeRule(9.5, 1310.2);
        CapitalCallNotice item = CapitalCallNotices.newCapitalCallNotice("x", "y");
        item.setAmount(1311.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
