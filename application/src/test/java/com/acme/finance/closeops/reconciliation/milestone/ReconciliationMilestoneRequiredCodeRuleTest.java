package com.acme.finance.closeops.reconciliation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ReconciliationMilestoneRequiredCodeRule rule = new ReconciliationMilestoneRequiredCodeRule("reconciliation milestone needs a value");
        ReconciliationMilestone item = ReconciliationMilestones.newReconciliationMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
