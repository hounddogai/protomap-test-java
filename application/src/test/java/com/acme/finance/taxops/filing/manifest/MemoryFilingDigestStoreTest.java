package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingDigestStore store = FilingDigestStores.newMemoryFilingDigestStore();
        FilingDigest item = FilingDigests.newFilingDigest("code-172", "label-678");
        store.save(item);
        FilingDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
