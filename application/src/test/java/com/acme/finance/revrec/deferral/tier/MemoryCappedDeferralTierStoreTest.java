package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedDeferralTierStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedDeferralTierStore store = CappedDeferralTierStores.newMemoryCappedDeferralTierStore();
        CappedDeferralTier item = CappedDeferralTiers.newCappedDeferralTier("code-580", "label-455");
        store.save(item);
        CappedDeferralTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
