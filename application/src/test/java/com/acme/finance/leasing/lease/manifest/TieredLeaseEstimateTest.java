package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLeaseEstimateTest {
    @Test
    void startsInOpen() {
        TieredLeaseEstimate item = TieredLeaseEstimates.newTieredLeaseEstimate("code-386", "title-558");
        assertEquals(TieredLeaseEstimateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        TieredLeaseEstimate item = TieredLeaseEstimates.newTieredLeaseEstimate("code-386", "title-558");
        try {
            item.moveTo(TieredLeaseEstimateStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredLeaseEstimateStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TieredLeaseEstimate item = TieredLeaseEstimates.newTieredLeaseEstimate("code-386", "title-558");
        item.setStatus(TieredLeaseEstimateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredLeaseEstimateStatus.OPEN), "move");
    }
}
