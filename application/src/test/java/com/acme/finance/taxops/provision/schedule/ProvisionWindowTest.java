package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionWindowTest {
    @Test
    void startsInRequested() {
        ProvisionWindow item = ProvisionWindows.newProvisionWindow("code-246", "title-796");
        assertEquals(ProvisionWindowStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ProvisionWindow item = ProvisionWindows.newProvisionWindow("code-246", "title-796");
        try {
            item.moveTo(ProvisionWindowStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionWindowStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ProvisionWindow item = ProvisionWindows.newProvisionWindow("code-246", "title-796");
        item.setStatus(ProvisionWindowStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionWindowStatus.REQUESTED), "move");
    }
}
