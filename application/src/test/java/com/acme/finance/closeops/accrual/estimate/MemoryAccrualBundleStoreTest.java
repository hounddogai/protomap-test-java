package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualBundleStore store = AccrualBundleStores.newMemoryAccrualBundleStore();
        AccrualBundle item = AccrualBundles.newAccrualBundle("code-576", "title-75");
        store.save(item);
        AccrualBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
