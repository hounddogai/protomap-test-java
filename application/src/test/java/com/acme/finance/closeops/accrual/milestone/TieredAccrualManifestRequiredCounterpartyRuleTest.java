package com.acme.finance.closeops.accrual.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredAccrualManifestRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        TieredAccrualManifestRequiredCounterpartyRule rule = new TieredAccrualManifestRequiredCounterpartyRule("tiered accrual manifest needs an entry");
        TieredAccrualManifest item = TieredAccrualManifests.newTieredAccrualManifest("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
