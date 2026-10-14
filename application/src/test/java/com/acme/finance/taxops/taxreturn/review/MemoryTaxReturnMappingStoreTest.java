package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnMappingStore store = TaxReturnMappingStores.newMemoryTaxReturnMappingStore();
        TaxReturnMapping item = TaxReturnMappings.newTaxReturnMapping("code-255", "label-834");
        store.save(item);
        TaxReturnMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
