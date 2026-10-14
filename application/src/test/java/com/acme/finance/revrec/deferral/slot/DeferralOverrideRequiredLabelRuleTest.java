package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralOverrideRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DeferralOverrideRequiredLabelRule rule = new DeferralOverrideRequiredLabelRule("deferral override needs an entry");
        DeferralOverride item = DeferralOverrides.newDeferralOverride("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
