package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationLedgerMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        ReconciliationLedgerMinimumRangeRule rule = new ReconciliationLedgerMinimumRangeRule(9.6, 2140.9);
        ReconciliationLedger item = ReconciliationLedgers.newReconciliationLedger("x", "y");
        item.setMinimum(2142.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
