package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DriverAdjustmentCodeLengthRule rule = new DriverAdjustmentCodeLengthRule(86400);
        DriverAdjustment item = DriverAdjustments.newDriverAdjustment("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
