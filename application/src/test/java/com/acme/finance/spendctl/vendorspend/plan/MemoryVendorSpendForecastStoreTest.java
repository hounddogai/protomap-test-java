package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendForecastStore store = VendorSpendForecastStores.newMemoryVendorSpendForecastStore();
        VendorSpendForecast item = VendorSpendForecasts.newVendorSpendForecast("code-339", "title-8");
        store.save(item);
        VendorSpendForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
