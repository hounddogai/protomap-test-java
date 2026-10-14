package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnAssignmentStore store = StatutoryReturnAssignmentStores.newMemoryStatutoryReturnAssignmentStore();
        StatutoryReturnAssignment item = StatutoryReturnAssignments.newStatutoryReturnAssignment("code-524", "title-822");
        store.save(item);
        StatutoryReturnAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
