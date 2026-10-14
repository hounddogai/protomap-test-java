package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationReservationTest {
    @Test
    void startsInRequested() {
        AllocationReservation item = AllocationReservations.newAllocationReservation("code-737", "title-167");
        assertEquals(AllocationReservationStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        AllocationReservation item = AllocationReservations.newAllocationReservation("code-737", "title-167");
        try {
            item.moveTo(AllocationReservationStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationReservationStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AllocationReservation item = AllocationReservations.newAllocationReservation("code-737", "title-167");
        item.setStatus(AllocationReservationStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationReservationStatus.REQUESTED), "move");
    }
}
