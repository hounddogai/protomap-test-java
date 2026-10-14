package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedScheduleGroupTest {
    @Test
    void startsInProposed() {
        CappedScheduleGroup item = CappedScheduleGroups.newCappedScheduleGroup("code-723", "title-603");
        assertEquals(CappedScheduleGroupStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CappedScheduleGroup item = CappedScheduleGroups.newCappedScheduleGroup("code-723", "title-603");
        try {
            item.moveTo(CappedScheduleGroupStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedScheduleGroupStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedScheduleGroup item = CappedScheduleGroups.newCappedScheduleGroup("code-723", "title-603");
        item.setStatus(CappedScheduleGroupStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedScheduleGroupStatus.PROPOSED), "move");
    }
}
