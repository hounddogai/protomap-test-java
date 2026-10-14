package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackVendorSpendForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackVendorSpendForecastStore store = FallbackVendorSpendForecastStores.newMemoryFallbackVendorSpendForecastStore();
        FallbackVendorSpendForecast item = FallbackVendorSpendForecasts.newFallbackVendorSpendForecast("code-458", "name-329");
        store.save(item);
        FallbackVendorSpendForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
