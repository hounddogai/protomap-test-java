package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCashPositionTargetMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        LenientCashPositionTargetMarginRangeRule rule = new LenientCashPositionTargetMarginRangeRule(1.4, 2780.7);
        LenientCashPositionTarget item = LenientCashPositionTargets.newLenientCashPositionTarget("x", "y");
        item.setMargin(2782.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
