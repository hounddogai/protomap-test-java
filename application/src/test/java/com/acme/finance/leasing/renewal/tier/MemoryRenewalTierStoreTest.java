package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalTierStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalTierStore store = RenewalTierStores.newMemoryRenewalTierStore();
        RenewalTier item = RenewalTiers.newRenewalTier("code-490", "label-632");
        store.save(item);
        RenewalTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
