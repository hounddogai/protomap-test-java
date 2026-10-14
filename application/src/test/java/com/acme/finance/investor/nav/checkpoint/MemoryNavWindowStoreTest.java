package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        NavWindowStore store = NavWindowStores.newMemoryNavWindowStore();
        NavWindow item = NavWindows.newNavWindow("code-363", "label-308");
        store.save(item);
        NavWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
