package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualDigestStore store = AccrualDigestStores.newMemoryAccrualDigestStore();
        AccrualDigest item = AccrualDigests.newAccrualDigest("code-334", "name-806");
        store.save(item);
        AccrualDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
