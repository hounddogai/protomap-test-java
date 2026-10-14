package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralBundleStore store = DeferralBundleStores.newMemoryDeferralBundleStore();
        DeferralBundle item = DeferralBundles.newDeferralBundle("code-45", "label-215");
        store.save(item);
        DeferralBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
