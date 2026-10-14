package com.acme.finance.closeops.elimination.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationNoticeTest {
    @Test
    void startsInOpen() {
        EliminationNotice item = EliminationNotices.newEliminationNotice("code-594", "label-134");
        assertEquals(EliminationNoticeStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        EliminationNotice item = EliminationNotices.newEliminationNotice("code-594", "label-134");
        try {
            item.moveTo(EliminationNoticeStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationNoticeStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        EliminationNotice item = EliminationNotices.newEliminationNotice("code-594", "label-134");
        item.setStatus(EliminationNoticeStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationNoticeStatus.OPEN), "move");
    }
}
