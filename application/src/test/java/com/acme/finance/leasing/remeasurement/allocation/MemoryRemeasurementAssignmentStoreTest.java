package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementAssignmentStore store = RemeasurementAssignmentStores.newMemoryRemeasurementAssignmentStore();
        RemeasurementAssignment item = RemeasurementAssignments.newRemeasurementAssignment("code-805", "name-851");
        store.save(item);
        RemeasurementAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
