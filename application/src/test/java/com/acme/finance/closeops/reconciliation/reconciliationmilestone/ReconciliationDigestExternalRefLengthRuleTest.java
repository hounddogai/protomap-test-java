package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationDigestExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        ReconciliationDigestExternalRefLengthRule rule = new ReconciliationDigestExternalRefLengthRule(255);
        ReconciliationDigest item = ReconciliationDigests.newReconciliationDigest("x", "y");
        item.setExternalRef("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
