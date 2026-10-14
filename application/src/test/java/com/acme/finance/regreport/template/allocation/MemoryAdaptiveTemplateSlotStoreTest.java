package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveTemplateSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveTemplateSlotStore store = AdaptiveTemplateSlotStores.newMemoryAdaptiveTemplateSlotStore();
        AdaptiveTemplateSlot item = AdaptiveTemplateSlots.newAdaptiveTemplateSlot("code-564", "name-366");
        store.save(item);
        AdaptiveTemplateSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
