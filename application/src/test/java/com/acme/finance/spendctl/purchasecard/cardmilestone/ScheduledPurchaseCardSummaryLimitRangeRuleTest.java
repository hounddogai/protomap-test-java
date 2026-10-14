package com.acme.finance.spendctl.purchasecard.cardmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardSummaryLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ScheduledPurchaseCardSummaryLimitRangeRule rule = new ScheduledPurchaseCardSummaryLimitRangeRule(16, 255);
        ScheduledPurchaseCardSummary item = ScheduledPurchaseCardSummaries.newScheduledPurchaseCardSummary("x", "y");
        item.setLimit(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
