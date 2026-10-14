package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingForecastStore store = BillingForecastStores.newMemoryBillingForecastStore();
        BillingForecast item = BillingForecasts.newBillingForecast("code-361", "title-91");
        store.save(item);
        BillingForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
