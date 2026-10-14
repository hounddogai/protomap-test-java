package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientRemeasurementLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientRemeasurementLedgerStore store = LenientRemeasurementLedgerStores.newMemoryLenientRemeasurementLedgerStore();
        LenientRemeasurementLedger item = LenientRemeasurementLedgers.newLenientRemeasurementLedger("code-681", "label-149");
        store.save(item);
        LenientRemeasurementLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
