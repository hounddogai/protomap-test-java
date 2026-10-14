package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepRequestUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        SweepRequestUnitLengthRule rule = new SweepRequestUnitLengthRule(120);
        SweepRequest item = SweepRequests.newSweepRequest("x", "y");
        item.setUnit("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
