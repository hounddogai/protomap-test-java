package com.acme.finance.fpna.driver.driveroverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverWindowTest {
    @Test
    void startsInCreated() {
        DriverWindow item = DriverWindows.newDriverWindow("code-564", "label-364");
        assertEquals(DriverWindowStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        DriverWindow item = DriverWindows.newDriverWindow("code-564", "label-364");
        try {
            item.moveTo(DriverWindowStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverWindowStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DriverWindow item = DriverWindows.newDriverWindow("code-564", "label-364");
        item.setStatus(DriverWindowStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverWindowStatus.CREATED), "move");
    }
}
