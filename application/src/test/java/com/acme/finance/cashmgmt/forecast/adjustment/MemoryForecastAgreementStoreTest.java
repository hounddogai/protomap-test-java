package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastAgreementStore store = ForecastAgreementStores.newMemoryForecastAgreementStore();
        ForecastAgreement item = ForecastAgreements.newForecastAgreement("code-276", "label-144");
        store.save(item);
        ForecastAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
