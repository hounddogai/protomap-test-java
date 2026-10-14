package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceAssignmentStore store = StandalonePriceAssignmentStores.newMemoryStandalonePriceAssignmentStore();
        StandalonePriceAssignment item = StandalonePriceAssignments.newStandalonePriceAssignment("code-716", "label-942");
        store.save(item);
        StandalonePriceAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
