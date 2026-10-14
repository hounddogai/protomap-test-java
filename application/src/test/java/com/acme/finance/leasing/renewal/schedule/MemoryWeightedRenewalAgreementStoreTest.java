package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedRenewalAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedRenewalAgreementStore store = WeightedRenewalAgreementStores.newMemoryWeightedRenewalAgreementStore();
        WeightedRenewalAgreement item = WeightedRenewalAgreements.newWeightedRenewalAgreement("code-192", "title-844");
        store.save(item);
        WeightedRenewalAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
