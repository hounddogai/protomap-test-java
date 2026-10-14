package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalWithholdingCheckpointTest {
    @Test
    void startsInProposed() {
        GlobalWithholdingCheckpoint item = GlobalWithholdingCheckpoints.newGlobalWithholdingCheckpoint("code-113", "title-897");
        assertEquals(GlobalWithholdingCheckpointStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        GlobalWithholdingCheckpoint item = GlobalWithholdingCheckpoints.newGlobalWithholdingCheckpoint("code-113", "title-897");
        try {
            item.moveTo(GlobalWithholdingCheckpointStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalWithholdingCheckpointStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalWithholdingCheckpoint item = GlobalWithholdingCheckpoints.newGlobalWithholdingCheckpoint("code-113", "title-897");
        item.setStatus(GlobalWithholdingCheckpointStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalWithholdingCheckpointStatus.PROPOSED), "move");
    }
}
