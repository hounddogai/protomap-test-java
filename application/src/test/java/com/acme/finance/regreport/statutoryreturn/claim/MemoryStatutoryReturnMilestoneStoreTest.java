package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnMilestoneStore store = StatutoryReturnMilestoneStores.newMemoryStatutoryReturnMilestoneStore();
        StatutoryReturnMilestone item = StatutoryReturnMilestones.newStatutoryReturnMilestone("code-242", "name-587");
        store.save(item);
        StatutoryReturnMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
