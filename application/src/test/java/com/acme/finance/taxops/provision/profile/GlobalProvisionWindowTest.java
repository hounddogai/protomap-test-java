package com.acme.finance.taxops.provision.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalProvisionWindowTest {
    @Test
    void startsInNew() {
        GlobalProvisionWindow item = GlobalProvisionWindows.newGlobalProvisionWindow("code-442", "name-114");
        assertEquals(GlobalProvisionWindowStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        GlobalProvisionWindow item = GlobalProvisionWindows.newGlobalProvisionWindow("code-442", "name-114");
        try {
            item.moveTo(GlobalProvisionWindowStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalProvisionWindowStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalProvisionWindow item = GlobalProvisionWindows.newGlobalProvisionWindow("code-442", "name-114");
        item.setStatus(GlobalProvisionWindowStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalProvisionWindowStatus.NEW), "move");
    }
}
