package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionTargetUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        CashPositionTargetUnitLengthRule rule = new CashPositionTargetUnitLengthRule(64);
        CashPositionTarget item = CashPositionTargets.newCashPositionTarget("x", "y");
        item.setUnit("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
