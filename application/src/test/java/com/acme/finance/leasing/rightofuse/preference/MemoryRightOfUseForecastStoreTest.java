package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseForecastStore store = RightOfUseForecastStores.newMemoryRightOfUseForecastStore();
        RightOfUseForecast item = RightOfUseForecasts.newRightOfUseForecast("code-908", "name-354");
        store.save(item);
        RightOfUseForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
