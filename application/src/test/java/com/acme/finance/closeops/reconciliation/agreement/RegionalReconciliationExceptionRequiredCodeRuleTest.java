package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalReconciliationExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalReconciliationExceptionRequiredCodeRule rule = new RegionalReconciliationExceptionRequiredCodeRule("regional reconciliation exception needs a value");
        RegionalReconciliationException item = RegionalReconciliationExceptions.newRegionalReconciliationException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
