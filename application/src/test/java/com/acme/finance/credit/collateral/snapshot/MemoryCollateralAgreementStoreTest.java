package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralAgreementStore store = CollateralAgreementStores.newMemoryCollateralAgreementStore();
        CollateralAgreement item = CollateralAgreements.newCollateralAgreement("code-595", "name-803");
        store.save(item);
        CollateralAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
