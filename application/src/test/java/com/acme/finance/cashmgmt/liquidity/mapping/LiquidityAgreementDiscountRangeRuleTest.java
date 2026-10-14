package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityAgreementDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        LiquidityAgreementDiscountRangeRule rule = new LiquidityAgreementDiscountRangeRule(2.1, 2723.1);
        LiquidityAgreement item = LiquidityAgreements.newLiquidityAgreement("x", "y");
        item.setDiscount(2724.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
