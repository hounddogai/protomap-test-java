package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackWithholdingDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackWithholdingDigestStore store = FallbackWithholdingDigestStores.newMemoryFallbackWithholdingDigestStore();
        FallbackWithholdingDigest item = FallbackWithholdingDigests.newFallbackWithholdingDigest("code-207", "name-812");
        store.save(item);
        FallbackWithholdingDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
