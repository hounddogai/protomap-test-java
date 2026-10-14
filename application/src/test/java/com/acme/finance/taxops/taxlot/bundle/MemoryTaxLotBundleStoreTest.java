package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotBundleStore store = TaxLotBundleStores.newMemoryTaxLotBundleStore();
        TaxLotBundle item = TaxLotBundles.newTaxLotBundle("code-546", "title-12");
        store.save(item);
        TaxLotBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
