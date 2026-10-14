package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCovenantBaselineTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingCovenantBaselineTitleLengthRule rule = new RollingCovenantBaselineTitleLengthRule(32);
        RollingCovenantBaseline item = RollingCovenantBaselines.newRollingCovenantBaseline("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
