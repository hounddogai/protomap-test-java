package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientReconciliationSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientReconciliationSummaryCodeLengthRule rule = new LenientReconciliationSummaryCodeLengthRule(1000);
        LenientReconciliationSummary item = LenientReconciliationSummaries.newLenientReconciliationSummary("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
