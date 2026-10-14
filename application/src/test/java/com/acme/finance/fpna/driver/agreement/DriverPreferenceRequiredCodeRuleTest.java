package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DriverPreferenceRequiredCodeRule rule = new DriverPreferenceRequiredCodeRule("driver preference needs a value");
        DriverPreference item = DriverPreferences.newDriverPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
