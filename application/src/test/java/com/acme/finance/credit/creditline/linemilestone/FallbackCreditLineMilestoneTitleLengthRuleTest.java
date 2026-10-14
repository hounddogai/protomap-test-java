package com.acme.finance.credit.creditline.linemilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCreditLineMilestoneTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        FallbackCreditLineMilestoneTitleLengthRule rule = new FallbackCreditLineMilestoneTitleLengthRule(80);
        FallbackCreditLineMilestone item = FallbackCreditLineMilestones.newFallbackCreditLineMilestone("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
