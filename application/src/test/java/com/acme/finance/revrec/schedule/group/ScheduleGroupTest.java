package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleGroupTest {
    @Test
    void startsInCreated() {
        ScheduleGroup item = ScheduleGroups.newScheduleGroup("code-51", "label-230");
        assertEquals(ScheduleGroupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ScheduleGroup item = ScheduleGroups.newScheduleGroup("code-51", "label-230");
        try {
            item.moveTo(ScheduleGroupStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleGroupStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduleGroup item = ScheduleGroups.newScheduleGroup("code-51", "label-230");
        item.setStatus(ScheduleGroupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleGroupStatus.CREATED), "move");
    }
}
