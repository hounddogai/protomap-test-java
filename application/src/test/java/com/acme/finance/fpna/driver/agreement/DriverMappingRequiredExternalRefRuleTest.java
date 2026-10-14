package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverMappingRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        DriverMappingRequiredExternalRefRule rule = new DriverMappingRequiredExternalRefRule("driver mapping needs a value");
        DriverMapping item = DriverMappings.newDriverMapping("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
