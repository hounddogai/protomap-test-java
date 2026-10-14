package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCashPositionRuleAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        LenientCashPositionRuleAmountRangeRule rule = new LenientCashPositionRuleAmountRangeRule(3.8, 4152.4);
        LenientCashPositionRule item = LenientCashPositionRules.newLenientCashPositionRule("x", "y");
        item.setAmount(4153.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
