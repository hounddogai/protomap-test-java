package com.acme.finance.closeops.reconciliation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationMilestoneRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        ReconciliationMilestoneRequiredCategoryRule rule = new ReconciliationMilestoneRequiredCategoryRule("reconciliation milestone needs this field");
        ReconciliationMilestone item = ReconciliationMilestones.newReconciliationMilestone("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
