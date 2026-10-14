package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationNoticeTest {
    @Test
    void startsInCreated() {
        AllocationNotice item = AllocationNotices.newAllocationNotice("code-810", "label-920");
        assertEquals(AllocationNoticeStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        AllocationNotice item = AllocationNotices.newAllocationNotice("code-810", "label-920");
        try {
            item.moveTo(AllocationNoticeStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationNoticeStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AllocationNotice item = AllocationNotices.newAllocationNotice("code-810", "label-920");
        item.setStatus(AllocationNoticeStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationNoticeStatus.CREATED), "move");
    }
}
