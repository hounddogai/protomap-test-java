package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCreditLineManifestTest {
    @Test
    void startsInPlanned() {
        ScheduledCreditLineManifest item = ScheduledCreditLineManifests.newScheduledCreditLineManifest("code-820", "label-844");
        assertEquals(ScheduledCreditLineManifestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        ScheduledCreditLineManifest item = ScheduledCreditLineManifests.newScheduledCreditLineManifest("code-820", "label-844");
        try {
            item.moveTo(ScheduledCreditLineManifestStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledCreditLineManifestStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledCreditLineManifest item = ScheduledCreditLineManifests.newScheduledCreditLineManifest("code-820", "label-844");
        item.setStatus(ScheduledCreditLineManifestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledCreditLineManifestStatus.PLANNED), "move");
    }
}
