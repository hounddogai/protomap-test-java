package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDeferralMilestoneRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CappedDeferralMilestoneRequiredLabelRule rule = new CappedDeferralMilestoneRequiredLabelRule("capped deferral milestone needs this field");
        CappedDeferralMilestone item = CappedDeferralMilestones.newCappedDeferralMilestone("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
