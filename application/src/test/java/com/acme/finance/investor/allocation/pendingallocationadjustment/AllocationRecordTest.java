package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationRecordTest {
    @Test
    void startsInOpen() {
        AllocationRecord item = AllocationRecords.newAllocationRecord("code-160", "label-287");
        assertEquals(AllocationRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        AllocationRecord item = AllocationRecords.newAllocationRecord("code-160", "label-287");
        try {
            item.moveTo(AllocationRecordStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationRecordStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AllocationRecord item = AllocationRecords.newAllocationRecord("code-160", "label-287");
        item.setStatus(AllocationRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationRecordStatus.OPEN), "move");
    }
}
