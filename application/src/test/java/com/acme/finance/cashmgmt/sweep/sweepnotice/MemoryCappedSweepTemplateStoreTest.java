package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedSweepTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedSweepTemplateStore store = CappedSweepTemplateStores.newMemoryCappedSweepTemplateStore();
        CappedSweepTemplate item = CappedSweepTemplates.newCappedSweepTemplate("code-230", "title-747");
        store.save(item);
        CappedSweepTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
