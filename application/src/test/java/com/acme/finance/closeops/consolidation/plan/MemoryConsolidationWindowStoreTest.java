package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationWindowStore store = ConsolidationWindowStores.newMemoryConsolidationWindowStore();
        ConsolidationWindow item = ConsolidationWindows.newConsolidationWindow("code-834", "label-22");
        store.save(item);
        ConsolidationWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
