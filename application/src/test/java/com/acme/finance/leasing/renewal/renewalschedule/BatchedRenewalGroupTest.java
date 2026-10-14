package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedRenewalGroupTest {
    @Test
    void startsInOpen() {
        BatchedRenewalGroup item = BatchedRenewalGroups.newBatchedRenewalGroup("code-42", "name-776");
        assertEquals(BatchedRenewalGroupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        BatchedRenewalGroup item = BatchedRenewalGroups.newBatchedRenewalGroup("code-42", "name-776");
        try {
            item.moveTo(BatchedRenewalGroupStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedRenewalGroupStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        BatchedRenewalGroup item = BatchedRenewalGroups.newBatchedRenewalGroup("code-42", "name-776");
        item.setStatus(BatchedRenewalGroupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedRenewalGroupStatus.OPEN), "move");
    }
}
