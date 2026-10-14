package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationForecastStore store = ReconciliationForecastStores.newMemoryReconciliationForecastStore();
        ReconciliationForecast item = ReconciliationForecasts.newReconciliationForecast("code-636", "title-477");
        store.save(item);
        ReconciliationForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
