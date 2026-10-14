package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePolicyBreachWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptivePolicyBreachWindowRequiredCodeRule rule = new AdaptivePolicyBreachWindowRequiredCodeRule("adaptive policy breach window needs a value");
        AdaptivePolicyBreachWindow item = AdaptivePolicyBreachWindows.newAdaptivePolicyBreachWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
