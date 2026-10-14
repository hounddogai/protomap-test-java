package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalStandalonePriceSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalStandalonePriceSlotStore store = GlobalStandalonePriceSlotStores.newMemoryGlobalStandalonePriceSlotStore();
        GlobalStandalonePriceSlot item = GlobalStandalonePriceSlots.newGlobalStandalonePriceSlot("code-134", "name-558");
        store.save(item);
        GlobalStandalonePriceSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
