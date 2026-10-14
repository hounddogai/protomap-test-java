package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioReservationTest {
    @Test
    void startsInIdle() {
        ScenarioReservation item = ScenarioReservations.newScenarioReservation("code-29", "title-639");
        assertEquals(ScenarioReservationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ScenarioReservation item = ScenarioReservations.newScenarioReservation("code-29", "title-639");
        try {
            item.moveTo(ScenarioReservationStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioReservationStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScenarioReservation item = ScenarioReservations.newScenarioReservation("code-29", "title-639");
        item.setStatus(ScenarioReservationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioReservationStatus.IDLE), "move");
    }
}
