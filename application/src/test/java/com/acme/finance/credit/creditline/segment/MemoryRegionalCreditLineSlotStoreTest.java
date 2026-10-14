package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalCreditLineSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalCreditLineSlotStore store = RegionalCreditLineSlotStores.newMemoryRegionalCreditLineSlotStore();
        RegionalCreditLineSlot item = RegionalCreditLineSlots.newRegionalCreditLineSlot("code-854", "label-748");
        store.save(item);
        RegionalCreditLineSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
