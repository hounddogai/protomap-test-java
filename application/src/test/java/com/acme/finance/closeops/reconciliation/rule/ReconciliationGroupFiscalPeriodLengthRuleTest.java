package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationGroupFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        ReconciliationGroupFiscalPeriodLengthRule rule = new ReconciliationGroupFiscalPeriodLengthRule(255);
        ReconciliationGroup item = ReconciliationGroups.newReconciliationGroup("x", "y");
        item.setFiscalPeriod("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
