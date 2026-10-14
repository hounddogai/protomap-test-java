package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotDigestStore store = TaxLotDigestStores.newMemoryTaxLotDigestStore();
        TaxLotDigest item = TaxLotDigests.newTaxLotDigest("code-922", "name-553");
        store.save(item);
        TaxLotDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
