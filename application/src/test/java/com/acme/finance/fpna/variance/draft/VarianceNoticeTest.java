package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceNoticeTest {
    @Test
    void startsInPlanned() {
        VarianceNotice item = VarianceNotices.newVarianceNotice("code-572", "title-979");
        assertEquals(VarianceNoticeStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        VarianceNotice item = VarianceNotices.newVarianceNotice("code-572", "title-979");
        try {
            item.moveTo(VarianceNoticeStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceNoticeStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        VarianceNotice item = VarianceNotices.newVarianceNotice("code-572", "title-979");
        item.setStatus(VarianceNoticeStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceNoticeStatus.PLANNED), "move");
    }
}
