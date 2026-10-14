package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCapitalCallTierDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        CappedCapitalCallTierDiscountRangeRule rule = new CappedCapitalCallTierDiscountRangeRule(4.4, 3977.9);
        CappedCapitalCallTier item = CappedCapitalCallTiers.newCappedCapitalCallTier("x", "y");
        item.setDiscount(3979.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
