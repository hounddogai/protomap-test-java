package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnDigestStore store = TaxReturnDigestStores.newMemoryTaxReturnDigestStore();
        TaxReturnDigest item = TaxReturnDigests.newTaxReturnDigest("code-338", "name-13");
        store.save(item);
        TaxReturnDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
