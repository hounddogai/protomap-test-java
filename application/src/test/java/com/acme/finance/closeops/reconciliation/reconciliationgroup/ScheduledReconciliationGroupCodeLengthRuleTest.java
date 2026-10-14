package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledReconciliationGroupCodeLengthRule rule = new ScheduledReconciliationGroupCodeLengthRule(3600);
        ScheduledReconciliationGroup item = ScheduledReconciliationGroups.newScheduledReconciliationGroup("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
