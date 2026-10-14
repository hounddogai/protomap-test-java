package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseDraftStore store = PeriodCloseDraftStores.newMemoryPeriodCloseDraftStore();
        PeriodCloseDraft item = PeriodCloseDrafts.newPeriodCloseDraft("code-811", "label-866");
        store.save(item);
        PeriodCloseDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
