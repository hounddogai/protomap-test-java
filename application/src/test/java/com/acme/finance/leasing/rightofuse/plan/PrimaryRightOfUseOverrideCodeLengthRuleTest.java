package com.acme.finance.leasing.rightofuse.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryRightOfUseOverrideCodeLengthRule rule = new PrimaryRightOfUseOverrideCodeLengthRule(86400);
        PrimaryRightOfUseOverride item = PrimaryRightOfUseOverrides.newPrimaryRightOfUseOverride("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
