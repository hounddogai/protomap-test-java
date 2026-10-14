package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultStatutoryReturnSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultStatutoryReturnSlotStore store = DefaultStatutoryReturnSlotStores.newMemoryDefaultStatutoryReturnSlotStore();
        DefaultStatutoryReturnSlot item = DefaultStatutoryReturnSlots.newDefaultStatutoryReturnSlot("code-238", "label-526");
        store.save(item);
        DefaultStatutoryReturnSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
