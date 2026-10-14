package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingAllocationForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingAllocationForecastStore store = PendingAllocationForecastStores.newMemoryPendingAllocationForecastStore();
        PendingAllocationForecast item = PendingAllocationForecasts.newPendingAllocationForecast("code-240", "label-922");
        store.save(item);
        PendingAllocationForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
