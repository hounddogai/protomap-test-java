package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePolicyBreachWindowRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        AdaptivePolicyBreachWindowRequiredChannelRule rule = new AdaptivePolicyBreachWindowRequiredChannelRule("adaptive policy breach window needs this field");
        AdaptivePolicyBreachWindow item = AdaptivePolicyBreachWindows.newAdaptivePolicyBreachWindow("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
