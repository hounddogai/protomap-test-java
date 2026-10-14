package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedNexusProfileTest {
    @Test
    void startsInIdle() {
        CappedNexusProfile item = CappedNexusProfiles.newCappedNexusProfile("code-455", "name-838");
        assertEquals(CappedNexusProfileStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        CappedNexusProfile item = CappedNexusProfiles.newCappedNexusProfile("code-455", "name-838");
        try {
            item.moveTo(CappedNexusProfileStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedNexusProfileStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CappedNexusProfile item = CappedNexusProfiles.newCappedNexusProfile("code-455", "name-838");
        item.setStatus(CappedNexusProfileStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedNexusProfileStatus.IDLE), "move");
    }
}
