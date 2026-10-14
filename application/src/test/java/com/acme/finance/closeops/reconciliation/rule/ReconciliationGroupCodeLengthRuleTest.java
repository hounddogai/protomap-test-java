package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReconciliationGroupCodeLengthRule rule = new ReconciliationGroupCodeLengthRule(86400);
        ReconciliationGroup item = ReconciliationGroups.newReconciliationGroup("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
