package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingVarianceDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingVarianceDraftStore store = RollingVarianceDraftStores.newMemoryRollingVarianceDraftStore();
        RollingVarianceDraft item = RollingVarianceDrafts.newRollingVarianceDraft("code-118", "name-541");
        store.save(item);
        RollingVarianceDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
