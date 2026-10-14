package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ReconciliationExceptionRequiredCodeRule rule = new ReconciliationExceptionRequiredCodeRule("reconciliation exception needs a value");
        ReconciliationException item = ReconciliationExceptions.newReconciliationException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
