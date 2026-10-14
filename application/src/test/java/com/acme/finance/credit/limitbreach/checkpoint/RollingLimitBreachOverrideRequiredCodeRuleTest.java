package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingLimitBreachOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingLimitBreachOverrideRequiredCodeRule rule = new RollingLimitBreachOverrideRequiredCodeRule("rolling limit breach override needs a value");
        RollingLimitBreachOverride item = RollingLimitBreachOverrides.newRollingLimitBreachOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
