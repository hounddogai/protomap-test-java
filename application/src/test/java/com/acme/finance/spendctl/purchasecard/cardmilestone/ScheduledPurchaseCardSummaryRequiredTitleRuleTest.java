package com.acme.finance.spendctl.purchasecard.cardmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardSummaryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduledPurchaseCardSummaryRequiredTitleRule rule = new ScheduledPurchaseCardSummaryRequiredTitleRule("scheduled purchase card summary needs an entry");
        ScheduledPurchaseCardSummary item = ScheduledPurchaseCardSummaries.newScheduledPurchaseCardSummary("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
