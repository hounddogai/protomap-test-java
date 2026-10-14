package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalFilingCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalFilingCycleStore store = GlobalFilingCycleStores.newMemoryGlobalFilingCycleStore();
        GlobalFilingCycle item = GlobalFilingCycles.newGlobalFilingCycle("code-542", "name-798");
        store.save(item);
        GlobalFilingCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
