package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverBundleRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        DriverBundleRequiredEntityCodeRule rule = new DriverBundleRequiredEntityCodeRule("driver bundle needs an entry");
        DriverBundle item = DriverBundles.newDriverBundle("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
