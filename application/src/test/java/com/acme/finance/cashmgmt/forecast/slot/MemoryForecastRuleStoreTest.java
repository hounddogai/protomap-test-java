package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastRuleStore store = ForecastRuleStores.newMemoryForecastRuleStore();
        ForecastRule item = ForecastRules.newForecastRule("code-166", "title-842");
        store.save(item);
        ForecastRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
