package com.acme.finance.credit.rating.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingAuditTest {
    @Test
    void startsInNew() {
        RatingAudit item = RatingAudits.newRatingAudit("code-14", "title-938");
        assertEquals(RatingAuditStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RatingAudit item = RatingAudits.newRatingAudit("code-14", "title-938");
        try {
            item.moveTo(RatingAuditStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingAuditStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RatingAudit item = RatingAudits.newRatingAudit("code-14", "title-938");
        item.setStatus(RatingAuditStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingAuditStatus.NEW), "move");
    }
}
