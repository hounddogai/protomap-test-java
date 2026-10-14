package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationClaimRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        ReconciliationClaimRetriesRangeRule rule = new ReconciliationClaimRetriesRangeRule(255, 255);
        ReconciliationClaim item = ReconciliationClaims.newReconciliationClaim("x", "y");
        item.setRetries(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
