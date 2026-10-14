package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingDeferralAdjustmentRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        RollingDeferralAdjustmentRequiredCostCenterRule rule = new RollingDeferralAdjustmentRequiredCostCenterRule("rolling deferral adjustment needs a value");
        RollingDeferralAdjustment item = RollingDeferralAdjustments.newRollingDeferralAdjustment("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
