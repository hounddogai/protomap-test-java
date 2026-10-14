package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledCovenantEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledCovenantEntryStore store = ScheduledCovenantEntryStores.newMemoryScheduledCovenantEntryStore();
        ScheduledCovenantEntry item = ScheduledCovenantEntries.newScheduledCovenantEntry("code-618", "title-597");
        store.save(item);
        ScheduledCovenantEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
