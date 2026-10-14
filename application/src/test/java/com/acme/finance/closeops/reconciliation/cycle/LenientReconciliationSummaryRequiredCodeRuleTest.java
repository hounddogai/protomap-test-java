package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientReconciliationSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientReconciliationSummaryRequiredCodeRule rule = new LenientReconciliationSummaryRequiredCodeRule("lenient reconciliation summary needs this field");
        LenientReconciliationSummary item = LenientReconciliationSummaries.newLenientReconciliationSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
