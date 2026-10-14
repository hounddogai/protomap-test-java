package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackDeferralOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackDeferralOverrideStore store = FallbackDeferralOverrideStores.newMemoryFallbackDeferralOverrideStore();
        FallbackDeferralOverride item = FallbackDeferralOverrides.newFallbackDeferralOverride("code-749", "name-309");
        store.save(item);
        FallbackDeferralOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
