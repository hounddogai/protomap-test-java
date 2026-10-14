package com.acme.finance.spendctl.purchasecard.cardmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardSummaryTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScheduledPurchaseCardSummaryTitleLengthRule rule = new ScheduledPurchaseCardSummaryTitleLengthRule(120);
        ScheduledPurchaseCardSummary item = ScheduledPurchaseCardSummaries.newScheduledPurchaseCardSummary("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
