package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityReservationTest {
    @Test
    void startsInRequested() {
        LiquidityReservation item = LiquidityReservations.newLiquidityReservation("code-912", "title-43");
        assertEquals(LiquidityReservationStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LiquidityReservation item = LiquidityReservations.newLiquidityReservation("code-912", "title-43");
        try {
            item.moveTo(LiquidityReservationStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityReservationStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LiquidityReservation item = LiquidityReservations.newLiquidityReservation("code-912", "title-43");
        item.setStatus(LiquidityReservationStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityReservationStatus.REQUESTED), "move");
    }
}
