package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAllocationLedgerTest {
    @Test
    void startsInCreated() {
        WeightedAllocationLedger item = WeightedAllocationLedgers.newWeightedAllocationLedger("code-201", "title-784");
        assertEquals(WeightedAllocationLedgerStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        WeightedAllocationLedger item = WeightedAllocationLedgers.newWeightedAllocationLedger("code-201", "title-784");
        try {
            item.moveTo(WeightedAllocationLedgerStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedAllocationLedgerStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WeightedAllocationLedger item = WeightedAllocationLedgers.newWeightedAllocationLedger("code-201", "title-784");
        item.setStatus(WeightedAllocationLedgerStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedAllocationLedgerStatus.CREATED), "move");
    }
}
