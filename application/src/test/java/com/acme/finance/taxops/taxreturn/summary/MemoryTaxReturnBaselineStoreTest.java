package com.acme.finance.taxops.taxreturn.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnBaselineStore store = TaxReturnBaselineStores.newMemoryTaxReturnBaselineStore();
        TaxReturnBaseline item = TaxReturnBaselines.newTaxReturnBaseline("code-816", "title-634");
        store.save(item);
        TaxReturnBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
