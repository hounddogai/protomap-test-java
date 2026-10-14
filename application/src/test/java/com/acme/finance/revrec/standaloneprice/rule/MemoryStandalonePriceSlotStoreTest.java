package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceSlotStore store = StandalonePriceSlotStores.newMemoryStandalonePriceSlotStore();
        StandalonePriceSlot item = StandalonePriceSlots.newStandalonePriceSlot("code-892", "name-401");
        store.save(item);
        StandalonePriceSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
