package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledLiquidityProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledLiquidityProfileStore store = ScheduledLiquidityProfileStores.newMemoryScheduledLiquidityProfileStore();
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("code-586", "name-954");
        store.save(item);
        ScheduledLiquidityProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
