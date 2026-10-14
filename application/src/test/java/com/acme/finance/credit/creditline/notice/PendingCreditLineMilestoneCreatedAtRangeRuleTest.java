package com.acme.finance.credit.creditline.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCreditLineMilestoneCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PendingCreditLineMilestoneCreatedAtRangeRule rule = new PendingCreditLineMilestoneCreatedAtRangeRule(80, 120);
        PendingCreditLineMilestone item = PendingCreditLineMilestones.newPendingCreditLineMilestone("x", "y");
        item.setCreatedAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
