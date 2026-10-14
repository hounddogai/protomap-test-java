package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachReservationTest {
    @Test
    void startsInIdle() {
        PolicyBreachReservation item = PolicyBreachReservations.newPolicyBreachReservation("code-315", "label-41");
        assertEquals(PolicyBreachReservationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        PolicyBreachReservation item = PolicyBreachReservations.newPolicyBreachReservation("code-315", "label-41");
        try {
            item.moveTo(PolicyBreachReservationStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachReservationStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PolicyBreachReservation item = PolicyBreachReservations.newPolicyBreachReservation("code-315", "label-41");
        item.setStatus(PolicyBreachReservationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachReservationStatus.IDLE), "move");
    }
}
