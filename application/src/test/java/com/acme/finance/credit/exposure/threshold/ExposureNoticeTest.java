package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureNoticeTest {
    @Test
    void startsInNew() {
        ExposureNotice item = ExposureNotices.newExposureNotice("code-715", "title-227");
        assertEquals(ExposureNoticeStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ExposureNotice item = ExposureNotices.newExposureNotice("code-715", "title-227");
        try {
            item.moveTo(ExposureNoticeStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureNoticeStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ExposureNotice item = ExposureNotices.newExposureNotice("code-715", "title-227");
        item.setStatus(ExposureNoticeStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureNoticeStatus.NEW), "move");
    }
}
