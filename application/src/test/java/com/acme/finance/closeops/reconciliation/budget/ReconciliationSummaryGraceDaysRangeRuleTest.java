package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationSummaryGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        ReconciliationSummaryGraceDaysRangeRule rule = new ReconciliationSummaryGraceDaysRangeRule(64, 120);
        ReconciliationSummary item = ReconciliationSummaries.newReconciliationSummary("x", "y");
        item.setGraceDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
