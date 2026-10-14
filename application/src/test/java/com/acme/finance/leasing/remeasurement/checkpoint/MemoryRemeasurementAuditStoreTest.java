package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementAuditStore store = RemeasurementAuditStores.newMemoryRemeasurementAuditStore();
        RemeasurementAudit item = RemeasurementAudits.newRemeasurementAudit("code-492", "name-681");
        store.save(item);
        RemeasurementAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
