package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationGroupWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        ScheduledReconciliationGroupWindowDaysRangeRule rule = new ScheduledReconciliationGroupWindowDaysRangeRule(32, 64);
        ScheduledReconciliationGroup item = ScheduledReconciliationGroups.newScheduledReconciliationGroup("x", "y");
        item.setWindowDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
