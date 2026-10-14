package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingDeferralAdjustmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RollingDeferralAdjustmentRequiredLabelRule rule = new RollingDeferralAdjustmentRequiredLabelRule("rolling deferral adjustment needs a value");
        RollingDeferralAdjustment item = RollingDeferralAdjustments.newRollingDeferralAdjustment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
