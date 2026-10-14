package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DriverAdjustmentRequiredCodeRule rule = new DriverAdjustmentRequiredCodeRule("driver adjustment needs a value");
        DriverAdjustment item = DriverAdjustments.newDriverAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
