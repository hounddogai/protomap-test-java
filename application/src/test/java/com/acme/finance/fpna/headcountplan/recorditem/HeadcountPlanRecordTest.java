package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanRecordTest {
    @Test
    void startsInCreated() {
        HeadcountPlanRecord item = HeadcountPlanRecords.newHeadcountPlanRecord("code-792", "label-126");
        assertEquals(HeadcountPlanRecordStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        HeadcountPlanRecord item = HeadcountPlanRecords.newHeadcountPlanRecord("code-792", "label-126");
        try {
            item.moveTo(HeadcountPlanRecordStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanRecordStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        HeadcountPlanRecord item = HeadcountPlanRecords.newHeadcountPlanRecord("code-792", "label-126");
        item.setStatus(HeadcountPlanRecordStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanRecordStatus.CREATED), "move");
    }
}
