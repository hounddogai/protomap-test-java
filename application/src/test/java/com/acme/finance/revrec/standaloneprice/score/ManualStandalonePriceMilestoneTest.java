package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualStandalonePriceMilestoneTest {
    @Test
    void startsInPlanned() {
        ManualStandalonePriceMilestone item = ManualStandalonePriceMilestones.newManualStandalonePriceMilestone("code-129", "title-917");
        assertEquals(ManualStandalonePriceMilestoneStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        ManualStandalonePriceMilestone item = ManualStandalonePriceMilestones.newManualStandalonePriceMilestone("code-129", "title-917");
        try {
            item.moveTo(ManualStandalonePriceMilestoneStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualStandalonePriceMilestoneStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ManualStandalonePriceMilestone item = ManualStandalonePriceMilestones.newManualStandalonePriceMilestone("code-129", "title-917");
        item.setStatus(ManualStandalonePriceMilestoneStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualStandalonePriceMilestoneStatus.PLANNED), "move");
    }
}
