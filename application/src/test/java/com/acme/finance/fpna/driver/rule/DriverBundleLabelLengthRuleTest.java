package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverBundleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DriverBundleLabelLengthRule rule = new DriverBundleLabelLengthRule(32);
        DriverBundle item = DriverBundles.newDriverBundle("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
