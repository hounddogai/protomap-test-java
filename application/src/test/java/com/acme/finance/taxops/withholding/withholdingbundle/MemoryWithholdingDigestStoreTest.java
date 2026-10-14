package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingDigestStore store = WithholdingDigestStores.newMemoryWithholdingDigestStore();
        WithholdingDigest item = WithholdingDigests.newWithholdingDigest("code-882", "title-632");
        store.save(item);
        WithholdingDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
