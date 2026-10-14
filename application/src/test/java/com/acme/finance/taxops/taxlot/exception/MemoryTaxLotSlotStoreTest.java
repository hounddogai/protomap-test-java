package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotSlotStore store = TaxLotSlotStores.newMemoryTaxLotSlotStore();
        TaxLotSlot item = TaxLotSlots.newTaxLotSlot("code-50", "title-480");
        store.save(item);
        TaxLotSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
