package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverPreferenceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DriverPreferenceLabelLengthRule rule = new DriverPreferenceLabelLengthRule(80);
        DriverPreference item = DriverPreferences.newDriverPreference("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
