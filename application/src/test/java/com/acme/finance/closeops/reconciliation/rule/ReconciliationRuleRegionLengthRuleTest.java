package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationRuleRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        ReconciliationRuleRegionLengthRule rule = new ReconciliationRuleRegionLengthRule(80);
        ReconciliationRule item = ReconciliationRules.newReconciliationRule("x", "y");
        item.setRegion("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
