package com.acme.finance.spendctl.purchasecard.cardmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledPurchaseCardSummaryCodeLengthRule rule = new ScheduledPurchaseCardSummaryCodeLengthRule(64);
        ScheduledPurchaseCardSummary item = ScheduledPurchaseCardSummaries.newScheduledPurchaseCardSummary("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
