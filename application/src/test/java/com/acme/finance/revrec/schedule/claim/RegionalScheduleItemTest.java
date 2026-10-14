package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalScheduleItemTest {
    @Test
    void startsInPlanned() {
        RegionalScheduleItem item = RegionalScheduleItems.newRegionalScheduleItem("code-179", "label-820");
        assertEquals(RegionalScheduleItemStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        RegionalScheduleItem item = RegionalScheduleItems.newRegionalScheduleItem("code-179", "label-820");
        try {
            item.moveTo(RegionalScheduleItemStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalScheduleItemStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalScheduleItem item = RegionalScheduleItems.newRegionalScheduleItem("code-179", "label-820");
        item.setStatus(RegionalScheduleItemStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalScheduleItemStatus.PLANNED), "move");
    }
}
