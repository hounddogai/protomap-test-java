package com.acme.finance.revrec.deferral.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralMilestoneEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        DeferralMilestoneEndsAtRangeRule rule = new DeferralMilestoneEndsAtRangeRule(1000, 3600);
        DeferralMilestone item = DeferralMilestones.newDeferralMilestone("x", "y");
        item.setEndsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
