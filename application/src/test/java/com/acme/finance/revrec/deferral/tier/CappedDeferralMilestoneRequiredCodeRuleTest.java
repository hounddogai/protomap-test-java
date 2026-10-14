package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDeferralMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedDeferralMilestoneRequiredCodeRule rule = new CappedDeferralMilestoneRequiredCodeRule("capped deferral milestone needs an entry");
        CappedDeferralMilestone item = CappedDeferralMilestones.newCappedDeferralMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
