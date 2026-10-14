package com.acme.finance.credit.creditline.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCreditLineMilestoneTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingCreditLineMilestoneTitleLengthRule rule = new PendingCreditLineMilestoneTitleLengthRule(255);
        PendingCreditLineMilestone item = PendingCreditLineMilestones.newPendingCreditLineMilestone("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
