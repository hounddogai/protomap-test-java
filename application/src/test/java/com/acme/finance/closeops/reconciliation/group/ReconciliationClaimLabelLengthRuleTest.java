package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationClaimLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ReconciliationClaimLabelLengthRule rule = new ReconciliationClaimLabelLengthRule(80);
        ReconciliationClaim item = ReconciliationClaims.newReconciliationClaim("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
