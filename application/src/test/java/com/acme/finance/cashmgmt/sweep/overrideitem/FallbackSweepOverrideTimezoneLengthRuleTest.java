package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackSweepOverrideTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        FallbackSweepOverrideTimezoneLengthRule rule = new FallbackSweepOverrideTimezoneLengthRule(16);
        FallbackSweepOverride item = FallbackSweepOverrides.newFallbackSweepOverride("x", "y");
        item.setTimezone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
