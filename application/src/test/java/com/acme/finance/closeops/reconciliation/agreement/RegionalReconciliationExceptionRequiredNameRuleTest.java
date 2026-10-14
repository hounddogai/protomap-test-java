package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalReconciliationExceptionRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalReconciliationExceptionRequiredNameRule rule = new RegionalReconciliationExceptionRequiredNameRule("regional reconciliation exception needs a value");
        RegionalReconciliationException item = RegionalReconciliationExceptions.newRegionalReconciliationException("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
