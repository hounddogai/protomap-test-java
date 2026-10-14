package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ReconciliationBaselineRequiredCodeRule rule = new ReconciliationBaselineRequiredCodeRule("reconciliation baseline needs a value");
        ReconciliationBaseline item = ReconciliationBaselines.newReconciliationBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
