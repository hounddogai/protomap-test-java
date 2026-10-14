package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackValidationSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackValidationSnapshotStore store = FallbackValidationSnapshotStores.newMemoryFallbackValidationSnapshotStore();
        FallbackValidationSnapshot item = FallbackValidationSnapshots.newFallbackValidationSnapshot("code-946", "title-928");
        store.save(item);
        FallbackValidationSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
