package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictLeaseMilestoneTest {
    @Test
    void startsInCreated() {
        StrictLeaseMilestone item = StrictLeaseMilestones.newStrictLeaseMilestone("code-984", "title-20");
        assertEquals(StrictLeaseMilestoneStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StrictLeaseMilestone item = StrictLeaseMilestones.newStrictLeaseMilestone("code-984", "title-20");
        try {
            item.moveTo(StrictLeaseMilestoneStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictLeaseMilestoneStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictLeaseMilestone item = StrictLeaseMilestones.newStrictLeaseMilestone("code-984", "title-20");
        item.setStatus(StrictLeaseMilestoneStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictLeaseMilestoneStatus.CREATED), "move");
    }
}
