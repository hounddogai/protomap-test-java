package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingRecordTest {
    @Test
    void startsInNew() {
        AdaptiveRatingRecord item = AdaptiveRatingRecords.newAdaptiveRatingRecord("code-671", "name-96");
        assertEquals(AdaptiveRatingRecordStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AdaptiveRatingRecord item = AdaptiveRatingRecords.newAdaptiveRatingRecord("code-671", "name-96");
        try {
            item.moveTo(AdaptiveRatingRecordStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveRatingRecordStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AdaptiveRatingRecord item = AdaptiveRatingRecords.newAdaptiveRatingRecord("code-671", "name-96");
        item.setStatus(AdaptiveRatingRecordStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveRatingRecordStatus.NEW), "move");
    }
}
