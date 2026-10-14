package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotForecastStore store = TaxLotForecastStores.newMemoryTaxLotForecastStore();
        TaxLotForecast item = TaxLotForecasts.newTaxLotForecast("code-172", "title-774");
        store.save(item);
        TaxLotForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
