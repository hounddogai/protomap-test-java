package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCashPositionBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualCashPositionBundleCodeLengthRule rule = new ManualCashPositionBundleCodeLengthRule(255);
        ManualCashPositionBundle item = ManualCashPositionBundles.newManualCashPositionBundle("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
