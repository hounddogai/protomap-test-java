package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationExceptionChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        ReconciliationExceptionChecksumLengthRule rule = new ReconciliationExceptionChecksumLengthRule(32);
        ReconciliationException item = ReconciliationExceptions.newReconciliationException("x", "y");
        item.setChecksum("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
