package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPoolOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictPoolOverrideRequiredCodeRule rule = new StrictPoolOverrideRequiredCodeRule("strict pool override needs a value");
        StrictPoolOverride item = StrictPoolOverrides.newStrictPoolOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
