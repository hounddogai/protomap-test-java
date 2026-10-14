package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationForecastStore store = AttestationForecastStores.newMemoryAttestationForecastStore();
        AttestationForecast item = AttestationForecasts.newAttestationForecast("code-347", "name-394");
        store.save(item);
        AttestationForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
