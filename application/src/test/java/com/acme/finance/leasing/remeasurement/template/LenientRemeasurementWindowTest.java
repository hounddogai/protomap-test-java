package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRemeasurementWindowTest {
    @Test
    void startsInProposed() {
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("code-275", "name-556");
        assertEquals(LenientRemeasurementWindowStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("code-275", "name-556");
        try {
            item.moveTo(LenientRemeasurementWindowStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientRemeasurementWindowStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("code-275", "name-556");
        item.setStatus(LenientRemeasurementWindowStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientRemeasurementWindowStatus.PROPOSED), "move");
    }
}
