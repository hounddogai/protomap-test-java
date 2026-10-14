package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverTargetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DriverTargetLabelLengthRule rule = new DriverTargetLabelLengthRule(80);
        DriverTarget item = DriverTargets.newDriverTarget("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
