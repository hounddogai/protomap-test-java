package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachAssignmentStore store = LimitBreachAssignmentStores.newMemoryLimitBreachAssignmentStore();
        LimitBreachAssignment item = LimitBreachAssignments.newLimitBreachAssignment("code-542", "name-568");
        store.save(item);
        LimitBreachAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
