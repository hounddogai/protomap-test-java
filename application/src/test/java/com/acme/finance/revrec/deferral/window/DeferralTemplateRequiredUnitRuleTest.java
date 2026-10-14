package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralTemplateRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        DeferralTemplateRequiredUnitRule rule = new DeferralTemplateRequiredUnitRule("deferral template needs this field");
        DeferralTemplate item = DeferralTemplates.newDeferralTemplate("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
