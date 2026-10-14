package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DriverBundleRequiredCodeRule rule = new DriverBundleRequiredCodeRule("driver bundle needs this field");
        DriverBundle item = DriverBundles.newDriverBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
