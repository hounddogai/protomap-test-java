package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationDigestBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        ReconciliationDigestBudgetRangeRule rule = new ReconciliationDigestBudgetRangeRule(4.1, 781.9);
        ReconciliationDigest item = ReconciliationDigests.newReconciliationDigest("x", "y");
        item.setBudget(783.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
