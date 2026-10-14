package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientAccrualDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientAccrualDigestStore store = LenientAccrualDigestStores.newMemoryLenientAccrualDigestStore();
        LenientAccrualDigest item = LenientAccrualDigests.newLenientAccrualDigest("code-45", "name-325");
        store.save(item);
        LenientAccrualDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
