package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverCycleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DriverCycleLabelLengthRule rule = new DriverCycleLabelLengthRule(32);
        DriverCycle item = DriverCycles.newDriverCycle("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
