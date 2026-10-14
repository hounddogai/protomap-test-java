package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalTaxLotForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalTaxLotForecastStore store = SeasonalTaxLotForecastStores.newMemorySeasonalTaxLotForecastStore();
        SeasonalTaxLotForecast item = SeasonalTaxLotForecasts.newSeasonalTaxLotForecast("code-447", "title-301");
        store.save(item);
        SeasonalTaxLotForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
