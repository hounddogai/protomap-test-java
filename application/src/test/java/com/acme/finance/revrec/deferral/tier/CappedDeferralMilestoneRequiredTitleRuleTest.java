package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDeferralMilestoneRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedDeferralMilestoneRequiredTitleRule rule = new CappedDeferralMilestoneRequiredTitleRule("capped deferral milestone needs this field");
        CappedDeferralMilestone item = CappedDeferralMilestones.newCappedDeferralMilestone("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
