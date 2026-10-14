package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingDriverTierStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingDriverTierStore store = RollingDriverTierStores.newMemoryRollingDriverTierStore();
        RollingDriverTier item = RollingDriverTiers.newRollingDriverTier("code-221", "title-537");
        store.save(item);
        RollingDriverTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
