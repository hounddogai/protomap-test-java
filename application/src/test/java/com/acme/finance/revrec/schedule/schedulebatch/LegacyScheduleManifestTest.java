package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyScheduleManifestTest {
    @Test
    void startsInRequested() {
        LegacyScheduleManifest item = LegacyScheduleManifests.newLegacyScheduleManifest("code-602", "name-901");
        assertEquals(LegacyScheduleManifestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LegacyScheduleManifest item = LegacyScheduleManifests.newLegacyScheduleManifest("code-602", "name-901");
        try {
            item.moveTo(LegacyScheduleManifestStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyScheduleManifestStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LegacyScheduleManifest item = LegacyScheduleManifests.newLegacyScheduleManifest("code-602", "name-901");
        item.setStatus(LegacyScheduleManifestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyScheduleManifestStatus.REQUESTED), "move");
    }
}
