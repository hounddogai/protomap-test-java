package com.acme.finance.revrec.deferral.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DeferralMilestoneCodeLengthRule rule = new DeferralMilestoneCodeLengthRule(16);
        DeferralMilestone item = DeferralMilestones.newDeferralMilestone("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
