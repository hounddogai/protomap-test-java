package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleTierStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleTierStore store = ScheduleTierStores.newMemoryScheduleTierStore();
        ScheduleTier item = ScheduleTiers.newScheduleTier("code-135", "name-422");
        store.save(item);
        ScheduleTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
