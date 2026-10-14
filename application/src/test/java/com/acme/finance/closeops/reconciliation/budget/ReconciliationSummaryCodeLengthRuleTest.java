package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReconciliationSummaryCodeLengthRule rule = new ReconciliationSummaryCodeLengthRule(1000);
        ReconciliationSummary item = ReconciliationSummaries.newReconciliationSummary("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
