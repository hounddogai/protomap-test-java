package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalReconciliationExceptionNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RegionalReconciliationExceptionNameLengthRule rule = new RegionalReconciliationExceptionNameLengthRule(64);
        RegionalReconciliationException item = RegionalReconciliationExceptions.newRegionalReconciliationException("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
