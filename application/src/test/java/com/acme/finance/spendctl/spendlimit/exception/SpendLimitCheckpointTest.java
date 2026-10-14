package com.acme.finance.spendctl.spendlimit.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitCheckpointTest {
    @Test
    void startsInProposed() {
        SpendLimitCheckpoint item = SpendLimitCheckpoints.newSpendLimitCheckpoint("code-625", "title-272");
        assertEquals(SpendLimitCheckpointStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        SpendLimitCheckpoint item = SpendLimitCheckpoints.newSpendLimitCheckpoint("code-625", "title-272");
        try {
            item.moveTo(SpendLimitCheckpointStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitCheckpointStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SpendLimitCheckpoint item = SpendLimitCheckpoints.newSpendLimitCheckpoint("code-625", "title-272");
        item.setStatus(SpendLimitCheckpointStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitCheckpointStatus.PROPOSED), "move");
    }
}
