package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveForecastRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveForecastRuleStore store = AdaptiveForecastRuleStores.newMemoryAdaptiveForecastRuleStore();
        AdaptiveForecastRule item = AdaptiveForecastRules.newAdaptiveForecastRule("code-569", "name-798");
        store.save(item);
        AdaptiveForecastRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
