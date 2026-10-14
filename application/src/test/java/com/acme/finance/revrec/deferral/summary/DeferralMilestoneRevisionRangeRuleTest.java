package com.acme.finance.revrec.deferral.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralMilestoneRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        DeferralMilestoneRevisionRangeRule rule = new DeferralMilestoneRevisionRangeRule(16, 120);
        DeferralMilestone item = DeferralMilestones.newDeferralMilestone("x", "y");
        item.setRevision(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
