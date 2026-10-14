package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralAdjustmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DeferralAdjustmentRequiredTitleRule rule = new DeferralAdjustmentRequiredTitleRule("deferral adjustment needs a value");
        DeferralAdjustment item = DeferralAdjustments.newDeferralAdjustment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
