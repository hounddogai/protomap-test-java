package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantDigestStore store = CovenantDigestStores.newMemoryCovenantDigestStore();
        CovenantDigest item = CovenantDigests.newCovenantDigest("code-115", "label-940");
        store.save(item);
        CovenantDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
