package com.acme.finance.leasing.rightofuse.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseOverrideTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PrimaryRightOfUseOverrideTitleLengthRule rule = new PrimaryRightOfUseOverrideTitleLengthRule(3600);
        PrimaryRightOfUseOverride item = PrimaryRightOfUseOverrides.newPrimaryRightOfUseOverride("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
