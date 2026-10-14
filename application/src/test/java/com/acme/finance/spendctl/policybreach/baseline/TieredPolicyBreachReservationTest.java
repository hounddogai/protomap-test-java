package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPolicyBreachReservationTest {
    @Test
    void startsInCreated() {
        TieredPolicyBreachReservation item = TieredPolicyBreachReservations.newTieredPolicyBreachReservation("code-25", "label-950");
        assertEquals(TieredPolicyBreachReservationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        TieredPolicyBreachReservation item = TieredPolicyBreachReservations.newTieredPolicyBreachReservation("code-25", "label-950");
        try {
            item.moveTo(TieredPolicyBreachReservationStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredPolicyBreachReservationStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TieredPolicyBreachReservation item = TieredPolicyBreachReservations.newTieredPolicyBreachReservation("code-25", "label-950");
        item.setStatus(TieredPolicyBreachReservationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredPolicyBreachReservationStatus.CREATED), "move");
    }
}
