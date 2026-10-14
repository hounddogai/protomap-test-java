package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualCovenantDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualCovenantDigestStore store = ManualCovenantDigestStores.newMemoryManualCovenantDigestStore();
        ManualCovenantDigest item = ManualCovenantDigests.newManualCovenantDigest("code-38", "name-419");
        store.save(item);
        ManualCovenantDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
