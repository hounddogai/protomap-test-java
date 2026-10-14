package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCashPositionTargetRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        LenientCashPositionTargetRetriesRangeRule rule = new LenientCashPositionTargetRetriesRangeRule(16, 32);
        LenientCashPositionTarget item = LenientCashPositionTargets.newLenientCashPositionTarget("x", "y");
        item.setRetries(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
