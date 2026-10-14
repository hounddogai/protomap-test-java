package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ReconciliationGroupRequiredLabelRule rule = new ReconciliationGroupRequiredLabelRule("reconciliation group needs an entry");
        ReconciliationGroup item = ReconciliationGroups.newReconciliationGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
