package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DriverMappingRequiredCodeRule rule = new DriverMappingRequiredCodeRule("driver mapping needs a value");
        DriverMapping item = DriverMappings.newDriverMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
