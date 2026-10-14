package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleManifestTest {
    @Test
    void startsInNew() {
        ScheduleManifest item = ScheduleManifests.newScheduleManifest("code-770", "title-468");
        assertEquals(ScheduleManifestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        ScheduleManifest item = ScheduleManifests.newScheduleManifest("code-770", "title-468");
        try {
            item.moveTo(ScheduleManifestStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleManifestStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScheduleManifest item = ScheduleManifests.newScheduleManifest("code-770", "title-468");
        item.setStatus(ScheduleManifestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleManifestStatus.NEW), "move");
    }
}
