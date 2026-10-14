package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationManifestRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        ReconciliationManifestRequiredCounterpartyRule rule = new ReconciliationManifestRequiredCounterpartyRule("reconciliation manifest needs this field");
        ReconciliationManifest item = ReconciliationManifests.newReconciliationManifest("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
