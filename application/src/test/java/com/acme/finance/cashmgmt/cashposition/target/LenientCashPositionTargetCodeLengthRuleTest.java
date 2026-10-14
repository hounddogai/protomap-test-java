package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCashPositionTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientCashPositionTargetCodeLengthRule rule = new LenientCashPositionTargetCodeLengthRule(80);
        LenientCashPositionTarget item = LenientCashPositionTargets.newLenientCashPositionTarget("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
