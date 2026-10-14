package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredNexusProfileTest {
    @Test
    void startsInIdle() {
        TieredNexusProfile item = TieredNexusProfiles.newTieredNexusProfile("code-407", "label-921");
        assertEquals(TieredNexusProfileStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        TieredNexusProfile item = TieredNexusProfiles.newTieredNexusProfile("code-407", "label-921");
        try {
            item.moveTo(TieredNexusProfileStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredNexusProfileStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TieredNexusProfile item = TieredNexusProfiles.newTieredNexusProfile("code-407", "label-921");
        item.setStatus(TieredNexusProfileStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredNexusProfileStatus.IDLE), "move");
    }
}
