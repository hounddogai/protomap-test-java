package com.acme.finance.closeops.accrual.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredAccrualManifestCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        TieredAccrualManifestCounterpartyLengthRule rule = new TieredAccrualManifestCounterpartyLengthRule(86400);
        TieredAccrualManifest item = TieredAccrualManifests.newTieredAccrualManifest("x", "y");
        item.setCounterparty("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
