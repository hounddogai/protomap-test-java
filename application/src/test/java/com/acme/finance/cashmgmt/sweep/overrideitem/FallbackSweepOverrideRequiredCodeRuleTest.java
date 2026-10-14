package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackSweepOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackSweepOverrideRequiredCodeRule rule = new FallbackSweepOverrideRequiredCodeRule("fallback sweep override needs a value");
        FallbackSweepOverride item = FallbackSweepOverrides.newFallbackSweepOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
