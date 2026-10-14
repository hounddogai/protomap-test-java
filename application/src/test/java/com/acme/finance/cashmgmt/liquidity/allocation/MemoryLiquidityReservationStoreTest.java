package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityReservationStore store = LiquidityReservationStores.newMemoryLiquidityReservationStore();
        LiquidityReservation item = LiquidityReservations.newLiquidityReservation("code-912", "title-43");
        store.save(item);
        LiquidityReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
