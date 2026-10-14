package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralThresholdRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DeferralThresholdRequiredTitleRule rule = new DeferralThresholdRequiredTitleRule("deferral threshold needs an entry");
        DeferralThreshold item = DeferralThresholds.newDeferralThreshold("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
