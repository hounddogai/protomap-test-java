package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackFundGroupQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        FallbackFundGroupQuantityRangeRule rule = new FallbackFundGroupQuantityRangeRule(64, 80);
        FallbackFundGroup item = FallbackFundGroups.newFallbackFundGroup("x", "y");
        item.setQuantity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
