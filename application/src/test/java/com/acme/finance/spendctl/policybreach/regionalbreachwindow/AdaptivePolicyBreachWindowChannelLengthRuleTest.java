package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePolicyBreachWindowChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        AdaptivePolicyBreachWindowChannelLengthRule rule = new AdaptivePolicyBreachWindowChannelLengthRule(1000);
        AdaptivePolicyBreachWindow item = AdaptivePolicyBreachWindows.newAdaptivePolicyBreachWindow("x", "y");
        item.setChannel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
