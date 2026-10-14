package com.acme.finance.taxops.taxreturn.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnOverrideStore store = TaxReturnOverrideStores.newMemoryTaxReturnOverrideStore();
        TaxReturnOverride item = TaxReturnOverrides.newTaxReturnOverride("code-228", "title-601");
        store.save(item);
        TaxReturnOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
