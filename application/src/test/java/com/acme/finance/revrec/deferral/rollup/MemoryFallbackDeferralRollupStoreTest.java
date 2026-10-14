package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackDeferralRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackDeferralRollupStore store = FallbackDeferralRollupStores.newMemoryFallbackDeferralRollupStore();
        FallbackDeferralRollup item = FallbackDeferralRollups.newFallbackDeferralRollup("code-577", "title-565");
        store.save(item);
        FallbackDeferralRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
