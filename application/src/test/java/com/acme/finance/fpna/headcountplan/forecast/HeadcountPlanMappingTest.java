package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanMappingTest {
    @Test
    void startsInRequested() {
        HeadcountPlanMapping item = HeadcountPlanMappings.newHeadcountPlanMapping("code-719", "name-470");
        assertEquals(HeadcountPlanMappingStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        HeadcountPlanMapping item = HeadcountPlanMappings.newHeadcountPlanMapping("code-719", "name-470");
        try {
            item.moveTo(HeadcountPlanMappingStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanMappingStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        HeadcountPlanMapping item = HeadcountPlanMappings.newHeadcountPlanMapping("code-719", "name-470");
        item.setStatus(HeadcountPlanMappingStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanMappingStatus.REQUESTED), "move");
    }
}
