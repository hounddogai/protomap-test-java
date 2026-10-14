package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverBaselineTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DriverBaselineTitleLengthRule rule = new DriverBaselineTitleLengthRule(80);
        DriverBaseline item = DriverBaselines.newDriverBaseline("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
