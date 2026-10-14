package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultCashPositionAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultCashPositionAssignmentStore store = DefaultCashPositionAssignmentStores.newMemoryDefaultCashPositionAssignmentStore();
        DefaultCashPositionAssignment item = DefaultCashPositionAssignments.newDefaultCashPositionAssignment("code-394", "label-276");
        store.save(item);
        DefaultCashPositionAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
