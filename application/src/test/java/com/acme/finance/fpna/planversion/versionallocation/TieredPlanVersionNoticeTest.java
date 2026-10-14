package com.acme.finance.fpna.planversion.versionallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPlanVersionNoticeTest {
    @Test
    void startsInNew() {
        TieredPlanVersionNotice item = TieredPlanVersionNotices.newTieredPlanVersionNotice("code-879", "title-532");
        assertEquals(TieredPlanVersionNoticeStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        TieredPlanVersionNotice item = TieredPlanVersionNotices.newTieredPlanVersionNotice("code-879", "title-532");
        try {
            item.moveTo(TieredPlanVersionNoticeStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredPlanVersionNoticeStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredPlanVersionNotice item = TieredPlanVersionNotices.newTieredPlanVersionNotice("code-879", "title-532");
        item.setStatus(TieredPlanVersionNoticeStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredPlanVersionNoticeStatus.NEW), "move");
    }
}
