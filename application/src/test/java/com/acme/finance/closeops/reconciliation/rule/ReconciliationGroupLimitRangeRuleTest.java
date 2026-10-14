package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationGroupLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ReconciliationGroupLimitRangeRule rule = new ReconciliationGroupLimitRangeRule(16, 80);
        ReconciliationGroup item = ReconciliationGroups.newReconciliationGroup("x", "y");
        item.setLimit(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
