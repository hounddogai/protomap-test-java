package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionSlotStore store = DistributionSlotStores.newMemoryDistributionSlotStore();
        DistributionSlot item = DistributionSlots.newDistributionSlot("code-454", "label-445");
        store.save(item);
        DistributionSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
