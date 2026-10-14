package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastNoticeTest {
    @Test
    void startsInProposed() {
        ForecastNotice item = ForecastNotices.newForecastNotice("code-83", "label-683");
        assertEquals(ForecastNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ForecastNotice item = ForecastNotices.newForecastNotice("code-83", "label-683");
        try {
            item.moveTo(ForecastNoticeStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastNoticeStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ForecastNotice item = ForecastNotices.newForecastNotice("code-83", "label-683");
        item.setStatus(ForecastNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastNoticeStatus.PROPOSED), "move");
    }
}
