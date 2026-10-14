package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPoolOverrideEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        StrictPoolOverrideEntityCodeLengthRule rule = new StrictPoolOverrideEntityCodeLengthRule(3600);
        StrictPoolOverride item = StrictPoolOverrides.newStrictPoolOverride("x", "y");
        item.setEntityCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
