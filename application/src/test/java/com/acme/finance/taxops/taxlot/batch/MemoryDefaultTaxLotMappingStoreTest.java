package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultTaxLotMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultTaxLotMappingStore store = DefaultTaxLotMappingStores.newMemoryDefaultTaxLotMappingStore();
        DefaultTaxLotMapping item = DefaultTaxLotMappings.newDefaultTaxLotMapping("code-953", "name-568");
        store.save(item);
        DefaultTaxLotMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
