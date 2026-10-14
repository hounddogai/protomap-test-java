package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ReconciliationSummaryNameLengthRule rule = new ReconciliationSummaryNameLengthRule(1000);
        ReconciliationSummary item = ReconciliationSummaries.newReconciliationSummary("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
