package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionAssignmentStore store = CashPositionAssignmentStores.newMemoryCashPositionAssignmentStore();
        CashPositionAssignment item = CashPositionAssignments.newCashPositionAssignment("code-158", "label-912");
        store.save(item);
        CashPositionAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
