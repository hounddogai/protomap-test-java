package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DriverBundleCodeLengthRule rule = new DriverBundleCodeLengthRule(16);
        DriverBundle item = DriverBundles.newDriverBundle("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
