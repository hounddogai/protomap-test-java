package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCashPositionBundleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ManualCashPositionBundleNameLengthRule rule = new ManualCashPositionBundleNameLengthRule(3600);
        ManualCashPositionBundle item = ManualCashPositionBundles.newManualCashPositionBundle("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
