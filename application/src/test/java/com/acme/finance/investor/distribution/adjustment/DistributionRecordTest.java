package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionRecordTest {
    @Test
    void startsInRequested() {
        DistributionRecord item = DistributionRecords.newDistributionRecord("code-578", "name-395");
        assertEquals(DistributionRecordStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        DistributionRecord item = DistributionRecords.newDistributionRecord("code-578", "name-395");
        try {
            item.moveTo(DistributionRecordStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionRecordStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        DistributionRecord item = DistributionRecords.newDistributionRecord("code-578", "name-395");
        item.setStatus(DistributionRecordStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionRecordStatus.REQUESTED), "move");
    }
}
