package com.acme.finance.taxops.nexus.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingNexusEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingNexusEntryStore store = PendingNexusEntryStores.newMemoryPendingNexusEntryStore();
        PendingNexusEntry item = PendingNexusEntries.newPendingNexusEntry("code-515", "title-803");
        store.save(item);
        PendingNexusEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
