package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryTaxReturnDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryTaxReturnDigestStore store = PrimaryTaxReturnDigestStores.newMemoryPrimaryTaxReturnDigestStore();
        PrimaryTaxReturnDigest item = PrimaryTaxReturnDigests.newPrimaryTaxReturnDigest("code-269", "title-42");
        store.save(item);
        PrimaryTaxReturnDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
