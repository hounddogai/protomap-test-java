package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationClaimOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        ReconciliationClaimOwnerIdLengthRule rule = new ReconciliationClaimOwnerIdLengthRule(255);
        ReconciliationClaim item = ReconciliationClaims.newReconciliationClaim("x", "y");
        item.setOwnerId("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
