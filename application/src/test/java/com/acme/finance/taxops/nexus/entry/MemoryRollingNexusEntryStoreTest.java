package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingNexusEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingNexusEntryStore store = RollingNexusEntryStores.newMemoryRollingNexusEntryStore();
        RollingNexusEntry item = RollingNexusEntries.newRollingNexusEntry("code-69", "label-577");
        store.save(item);
        RollingNexusEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
