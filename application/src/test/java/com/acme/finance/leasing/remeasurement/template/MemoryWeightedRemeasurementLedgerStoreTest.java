package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedRemeasurementLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedRemeasurementLedgerStore store = WeightedRemeasurementLedgerStores.newMemoryWeightedRemeasurementLedgerStore();
        WeightedRemeasurementLedger item = WeightedRemeasurementLedgers.newWeightedRemeasurementLedger("code-716", "name-989");
        store.save(item);
        WeightedRemeasurementLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
