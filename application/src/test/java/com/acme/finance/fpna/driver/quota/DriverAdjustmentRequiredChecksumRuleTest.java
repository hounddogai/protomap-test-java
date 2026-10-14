package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverAdjustmentRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        DriverAdjustmentRequiredChecksumRule rule = new DriverAdjustmentRequiredChecksumRule("driver adjustment needs this field");
        DriverAdjustment item = DriverAdjustments.newDriverAdjustment("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
