package com.acme.finance.credit.covenant.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackCovenantRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackCovenantRecordStore store = FallbackCovenantRecordStores.newMemoryFallbackCovenantRecordStore();
        FallbackCovenantRecord item = FallbackCovenantRecords.newFallbackCovenantRecord("code-900", "title-191");
        store.save(item);
        FallbackCovenantRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
