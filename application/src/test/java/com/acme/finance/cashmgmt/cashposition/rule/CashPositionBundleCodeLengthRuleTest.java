package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CashPositionBundleCodeLengthRule rule = new CashPositionBundleCodeLengthRule(32);
        CashPositionBundle item = CashPositionBundles.newCashPositionBundle("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
