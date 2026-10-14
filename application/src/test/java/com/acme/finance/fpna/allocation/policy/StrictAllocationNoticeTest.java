package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAllocationNoticeTest {
    @Test
    void startsInDraft() {
        StrictAllocationNotice item = StrictAllocationNotices.newStrictAllocationNotice("code-191", "label-124");
        assertEquals(StrictAllocationNoticeStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        StrictAllocationNotice item = StrictAllocationNotices.newStrictAllocationNotice("code-191", "label-124");
        try {
            item.moveTo(StrictAllocationNoticeStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictAllocationNoticeStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StrictAllocationNotice item = StrictAllocationNotices.newStrictAllocationNotice("code-191", "label-124");
        item.setStatus(StrictAllocationNoticeStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictAllocationNoticeStatus.DRAFT), "move");
    }
}
