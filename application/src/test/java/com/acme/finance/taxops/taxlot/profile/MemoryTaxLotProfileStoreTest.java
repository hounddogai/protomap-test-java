package com.acme.finance.taxops.taxlot.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotProfileStore store = TaxLotProfileStores.newMemoryTaxLotProfileStore();
        TaxLotProfile item = TaxLotProfiles.newTaxLotProfile("code-824", "title-779");
        store.save(item);
        TaxLotProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
