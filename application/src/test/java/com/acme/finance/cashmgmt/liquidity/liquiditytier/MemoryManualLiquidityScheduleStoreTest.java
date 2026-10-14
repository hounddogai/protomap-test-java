package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualLiquidityScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualLiquidityScheduleStore store = ManualLiquidityScheduleStores.newMemoryManualLiquidityScheduleStore();
        ManualLiquiditySchedule item = ManualLiquiditySchedules.newManualLiquiditySchedule("code-415", "title-971");
        store.save(item);
        ManualLiquiditySchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
