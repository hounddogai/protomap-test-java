package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationGroupRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        ScheduledReconciliationGroupRequiredLocaleRule rule = new ScheduledReconciliationGroupRequiredLocaleRule("scheduled reconciliation group needs a value");
        ScheduledReconciliationGroup item = ScheduledReconciliationGroups.newScheduledReconciliationGroup("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
