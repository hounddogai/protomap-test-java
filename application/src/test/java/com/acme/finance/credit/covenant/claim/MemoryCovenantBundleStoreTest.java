package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantBundleStore store = CovenantBundleStores.newMemoryCovenantBundleStore();
        CovenantBundle item = CovenantBundles.newCovenantBundle("code-879", "name-498");
        store.save(item);
        CovenantBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
