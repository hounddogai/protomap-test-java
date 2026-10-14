package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedForecastAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedForecastAuditStore store = CappedForecastAuditStores.newMemoryCappedForecastAuditStore();
        CappedForecastAudit item = CappedForecastAudits.newCappedForecastAudit("code-866", "name-906");
        store.save(item);
        CappedForecastAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
