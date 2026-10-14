package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReconciliationExceptionCodeLengthRule rule = new ReconciliationExceptionCodeLengthRule(255);
        ReconciliationException item = ReconciliationExceptions.newReconciliationException("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
