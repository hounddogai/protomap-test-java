package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseLedgerUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        LeaseLedgerUpdatedAtRangeRule rule = new LeaseLedgerUpdatedAtRangeRule(255, 3600);
        LeaseLedger item = LeaseLedgers.newLeaseLedger("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
