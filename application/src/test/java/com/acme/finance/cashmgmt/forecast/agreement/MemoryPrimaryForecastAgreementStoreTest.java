package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryForecastAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryForecastAgreementStore store = PrimaryForecastAgreementStores.newMemoryPrimaryForecastAgreementStore();
        PrimaryForecastAgreement item = PrimaryForecastAgreements.newPrimaryForecastAgreement("code-599", "name-564");
        store.save(item);
        PrimaryForecastAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
