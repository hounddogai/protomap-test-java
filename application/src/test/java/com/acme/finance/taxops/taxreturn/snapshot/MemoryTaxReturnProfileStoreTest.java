package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnProfileStore store = TaxReturnProfileStores.newMemoryTaxReturnProfileStore();
        TaxReturnProfile item = TaxReturnProfiles.newTaxReturnProfile("code-893", "name-507");
        store.save(item);
        TaxReturnProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
