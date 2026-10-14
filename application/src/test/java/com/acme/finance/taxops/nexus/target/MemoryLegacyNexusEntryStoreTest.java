package com.acme.finance.taxops.nexus.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyNexusEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyNexusEntryStore store = LegacyNexusEntryStores.newMemoryLegacyNexusEntryStore();
        LegacyNexusEntry item = LegacyNexusEntries.newLegacyNexusEntry("code-73", "title-415");
        store.save(item);
        LegacyNexusEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
