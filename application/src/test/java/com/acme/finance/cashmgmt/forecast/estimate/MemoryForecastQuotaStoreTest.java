package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastQuotaStore store = ForecastQuotaStores.newMemoryForecastQuotaStore();
        ForecastQuota item = ForecastQuotas.newForecastQuota("code-50", "title-43");
        store.save(item);
        ForecastQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
