package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackDriverDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackDriverDigestStore store = FallbackDriverDigestStores.newMemoryFallbackDriverDigestStore();
        FallbackDriverDigest item = FallbackDriverDigests.newFallbackDriverDigest("code-107", "name-705");
        store.save(item);
        FallbackDriverDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
