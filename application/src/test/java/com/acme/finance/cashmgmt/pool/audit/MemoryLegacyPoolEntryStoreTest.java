package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyPoolEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyPoolEntryStore store = LegacyPoolEntryStores.newMemoryLegacyPoolEntryStore();
        LegacyPoolEntry item = LegacyPoolEntries.newLegacyPoolEntry("code-288", "label-890");
        store.save(item);
        LegacyPoolEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
