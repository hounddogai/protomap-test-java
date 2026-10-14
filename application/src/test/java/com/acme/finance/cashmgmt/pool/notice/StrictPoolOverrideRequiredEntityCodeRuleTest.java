package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPoolOverrideRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        StrictPoolOverrideRequiredEntityCodeRule rule = new StrictPoolOverrideRequiredEntityCodeRule("strict pool override needs an entry");
        StrictPoolOverride item = StrictPoolOverrides.newStrictPoolOverride("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
