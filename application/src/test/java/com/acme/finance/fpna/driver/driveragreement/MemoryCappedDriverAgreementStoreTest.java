package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedDriverAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedDriverAgreementStore store = CappedDriverAgreementStores.newMemoryCappedDriverAgreementStore();
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("code-156", "title-24");
        store.save(item);
        CappedDriverAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
