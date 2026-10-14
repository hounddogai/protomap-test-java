package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalPolicyBreachForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalPolicyBreachForecastStore store = SeasonalPolicyBreachForecastStores.newMemorySeasonalPolicyBreachForecastStore();
        SeasonalPolicyBreachForecast item = SeasonalPolicyBreachForecasts.newSeasonalPolicyBreachForecast("code-932", "name-133");
        store.save(item);
        SeasonalPolicyBreachForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
