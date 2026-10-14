package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DriverBaselineCodeLengthRule rule = new DriverBaselineCodeLengthRule(120);
        DriverBaseline item = DriverBaselines.newDriverBaseline("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
