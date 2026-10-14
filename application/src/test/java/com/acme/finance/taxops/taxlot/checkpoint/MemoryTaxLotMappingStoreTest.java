package com.acme.finance.taxops.taxlot.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotMappingStore store = TaxLotMappingStores.newMemoryTaxLotMappingStore();
        TaxLotMapping item = TaxLotMappings.newTaxLotMapping("code-985", "label-952");
        store.save(item);
        TaxLotMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
