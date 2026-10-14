package com.acme.finance.credit.creditline.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCreditLineMilestoneValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        PendingCreditLineMilestoneValueDateRangeRule rule = new PendingCreditLineMilestoneValueDateRangeRule(80, 255);
        PendingCreditLineMilestone item = PendingCreditLineMilestones.newPendingCreditLineMilestone("x", "y");
        item.setValueDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
