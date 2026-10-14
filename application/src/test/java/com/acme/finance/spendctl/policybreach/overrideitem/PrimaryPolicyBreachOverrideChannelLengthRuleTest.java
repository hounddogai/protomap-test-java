package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryPolicyBreachOverrideChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        PrimaryPolicyBreachOverrideChannelLengthRule rule = new PrimaryPolicyBreachOverrideChannelLengthRule(1000);
        PrimaryPolicyBreachOverride item = PrimaryPolicyBreachOverrides.newPrimaryPolicyBreachOverride("x", "y");
        item.setChannel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
