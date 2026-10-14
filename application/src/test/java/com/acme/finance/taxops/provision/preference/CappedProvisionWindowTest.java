package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedProvisionWindowTest {
    @Test
    void startsInProposed() {
        CappedProvisionWindow item = CappedProvisionWindows.newCappedProvisionWindow("code-349", "title-132");
        assertEquals(CappedProvisionWindowStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        CappedProvisionWindow item = CappedProvisionWindows.newCappedProvisionWindow("code-349", "title-132");
        try {
            item.moveTo(CappedProvisionWindowStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedProvisionWindowStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedProvisionWindow item = CappedProvisionWindows.newCappedProvisionWindow("code-349", "title-132");
        item.setStatus(CappedProvisionWindowStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedProvisionWindowStatus.PROPOSED), "move");
    }
}
