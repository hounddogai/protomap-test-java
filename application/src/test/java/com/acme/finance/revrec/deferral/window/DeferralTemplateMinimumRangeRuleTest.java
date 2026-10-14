package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralTemplateMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        DeferralTemplateMinimumRangeRule rule = new DeferralTemplateMinimumRangeRule(0.7, 1297.1);
        DeferralTemplate item = DeferralTemplates.newDeferralTemplate("x", "y");
        item.setMinimum(1298.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
