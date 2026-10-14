package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ReconciliationManifestRequiredCodeRule rule = new ReconciliationManifestRequiredCodeRule("reconciliation manifest needs this field");
        ReconciliationManifest item = ReconciliationManifests.newReconciliationManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
