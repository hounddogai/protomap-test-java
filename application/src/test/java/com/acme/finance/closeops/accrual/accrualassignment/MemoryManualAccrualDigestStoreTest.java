package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualAccrualDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualAccrualDigestStore store = ManualAccrualDigestStores.newMemoryManualAccrualDigestStore();
        ManualAccrualDigest item = ManualAccrualDigests.newManualAccrualDigest("code-981", "name-683");
        store.save(item);
        ManualAccrualDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
