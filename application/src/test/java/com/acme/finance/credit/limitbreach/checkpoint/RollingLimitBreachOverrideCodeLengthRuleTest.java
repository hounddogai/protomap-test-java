package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingLimitBreachOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingLimitBreachOverrideCodeLengthRule rule = new RollingLimitBreachOverrideCodeLengthRule(255);
        RollingLimitBreachOverride item = RollingLimitBreachOverrides.newRollingLimitBreachOverride("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
