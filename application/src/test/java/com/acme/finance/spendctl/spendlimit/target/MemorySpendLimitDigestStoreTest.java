package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitDigestStore store = SpendLimitDigestStores.newMemorySpendLimitDigestStore();
        SpendLimitDigest item = SpendLimitDigests.newSpendLimitDigest("code-718", "name-748");
        store.save(item);
        SpendLimitDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
