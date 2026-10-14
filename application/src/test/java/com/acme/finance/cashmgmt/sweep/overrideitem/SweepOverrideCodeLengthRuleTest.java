package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SweepOverrideCodeLengthRule rule = new SweepOverrideCodeLengthRule(255);
        SweepOverride item = SweepOverrides.newSweepOverride("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
