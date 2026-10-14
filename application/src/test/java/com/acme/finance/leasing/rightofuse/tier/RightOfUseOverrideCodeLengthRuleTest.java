package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RightOfUseOverrideCodeLengthRule rule = new RightOfUseOverrideCodeLengthRule(3600);
        RightOfUseOverride item = RightOfUseOverrides.newRightOfUseOverride("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
