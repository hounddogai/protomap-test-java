package com.acme.finance.taxops.withholding.withholdingreview;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedWithholdingRequestTest {
    @Test
    void startsInOpen() {
        WeightedWithholdingRequest item = WeightedWithholdingRequests.newWeightedWithholdingRequest("code-160", "title-659");
        assertEquals(WeightedWithholdingRequestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        WeightedWithholdingRequest item = WeightedWithholdingRequests.newWeightedWithholdingRequest("code-160", "title-659");
        try {
            item.moveTo(WeightedWithholdingRequestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedWithholdingRequestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WeightedWithholdingRequest item = WeightedWithholdingRequests.newWeightedWithholdingRequest("code-160", "title-659");
        item.setStatus(WeightedWithholdingRequestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedWithholdingRequestStatus.OPEN), "move");
    }
}
