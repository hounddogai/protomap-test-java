package com.acme.finance.taxops.provision.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientProvisionWindowTest {
    @Test
    void startsInDraft() {
        LenientProvisionWindow item = LenientProvisionWindows.newLenientProvisionWindow("code-73", "name-753");
        assertEquals(LenientProvisionWindowStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LenientProvisionWindow item = LenientProvisionWindows.newLenientProvisionWindow("code-73", "name-753");
        try {
            item.moveTo(LenientProvisionWindowStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientProvisionWindowStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LenientProvisionWindow item = LenientProvisionWindows.newLenientProvisionWindow("code-73", "name-753");
        item.setStatus(LenientProvisionWindowStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientProvisionWindowStatus.DRAFT), "move");
    }
}
