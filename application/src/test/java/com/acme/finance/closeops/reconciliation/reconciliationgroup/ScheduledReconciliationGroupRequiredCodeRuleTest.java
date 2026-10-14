package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledReconciliationGroupRequiredCodeRule rule = new ScheduledReconciliationGroupRequiredCodeRule("scheduled reconciliation group needs this field");
        ScheduledReconciliationGroup item = ScheduledReconciliationGroups.newScheduledReconciliationGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
