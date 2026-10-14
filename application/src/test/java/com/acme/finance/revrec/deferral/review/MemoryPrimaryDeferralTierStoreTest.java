package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryDeferralTierStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryDeferralTierStore store = PrimaryDeferralTierStores.newMemoryPrimaryDeferralTierStore();
        PrimaryDeferralTier item = PrimaryDeferralTiers.newPrimaryDeferralTier("code-111", "label-145");
        store.save(item);
        PrimaryDeferralTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
