package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackDeferralBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackDeferralBundleStore store = FallbackDeferralBundleStores.newMemoryFallbackDeferralBundleStore();
        FallbackDeferralBundle item = FallbackDeferralBundles.newFallbackDeferralBundle("code-630", "title-708");
        store.save(item);
        FallbackDeferralBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
