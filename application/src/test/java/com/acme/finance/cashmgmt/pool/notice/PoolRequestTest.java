package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolRequestTest {
    @Test
    void startsInOpen() {
        PoolRequest item = PoolRequests.newPoolRequest("code-661", "label-181");
        assertEquals(PoolRequestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PoolRequest item = PoolRequests.newPoolRequest("code-661", "label-181");
        try {
            item.moveTo(PoolRequestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolRequestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PoolRequest item = PoolRequests.newPoolRequest("code-661", "label-181");
        item.setStatus(PoolRequestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolRequestStatus.OPEN), "move");
    }
}
