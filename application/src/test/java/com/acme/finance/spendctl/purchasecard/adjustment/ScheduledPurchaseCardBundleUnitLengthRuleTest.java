package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardBundleUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        ScheduledPurchaseCardBundleUnitLengthRule rule = new ScheduledPurchaseCardBundleUnitLengthRule(3600);
        ScheduledPurchaseCardBundle item = ScheduledPurchaseCardBundles.newScheduledPurchaseCardBundle("x", "y");
        item.setUnit("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
