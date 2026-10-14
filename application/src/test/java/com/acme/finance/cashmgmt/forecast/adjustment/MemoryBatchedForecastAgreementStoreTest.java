package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedForecastAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedForecastAgreementStore store = BatchedForecastAgreementStores.newMemoryBatchedForecastAgreementStore();
        BatchedForecastAgreement item = BatchedForecastAgreements.newBatchedForecastAgreement("code-487", "name-667");
        store.save(item);
        BatchedForecastAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
