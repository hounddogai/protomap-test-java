package com.acme.finance.fpna.allocation.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationNoticeTest {
    @Test
    void startsInProposed() {
        AllocationNotice item = AllocationNotices.newAllocationNotice("code-813", "title-741");
        assertEquals(AllocationNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        AllocationNotice item = AllocationNotices.newAllocationNotice("code-813", "title-741");
        try {
            item.moveTo(AllocationNoticeStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationNoticeStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AllocationNotice item = AllocationNotices.newAllocationNotice("code-813", "title-741");
        item.setStatus(AllocationNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationNoticeStatus.PROPOSED), "move");
    }
}
