package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingFundTierStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingFundTierStore store = RollingFundTierStores.newMemoryRollingFundTierStore();
        RollingFundTier item = RollingFundTiers.newRollingFundTier("code-993", "title-113");
        store.save(item);
        RollingFundTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
