package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingAccrualManifestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingAccrualManifestRequiredNameRule rule = new PendingAccrualManifestRequiredNameRule("pending accrual manifest needs an entry");
        PendingAccrualManifest item = PendingAccrualManifests.newPendingAccrualManifest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
