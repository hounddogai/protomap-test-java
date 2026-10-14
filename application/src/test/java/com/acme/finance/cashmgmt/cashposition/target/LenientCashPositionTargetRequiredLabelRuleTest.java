package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCashPositionTargetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LenientCashPositionTargetRequiredLabelRule rule = new LenientCashPositionTargetRequiredLabelRule("lenient cash position target needs an entry");
        LenientCashPositionTarget item = LenientCashPositionTargets.newLenientCashPositionTarget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
