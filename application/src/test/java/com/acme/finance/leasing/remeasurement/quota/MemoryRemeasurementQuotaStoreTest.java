package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementQuotaStore store = RemeasurementQuotaStores.newMemoryRemeasurementQuotaStore();
        RemeasurementQuota item = RemeasurementQuotas.newRemeasurementQuota("code-83", "name-471");
        store.save(item);
        RemeasurementQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
