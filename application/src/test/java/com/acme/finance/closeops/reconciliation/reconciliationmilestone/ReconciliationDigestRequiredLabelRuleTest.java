package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationDigestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ReconciliationDigestRequiredLabelRule rule = new ReconciliationDigestRequiredLabelRule("reconciliation digest needs an entry");
        ReconciliationDigest item = ReconciliationDigests.newReconciliationDigest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
