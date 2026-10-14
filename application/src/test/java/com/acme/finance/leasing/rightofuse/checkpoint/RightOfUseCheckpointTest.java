package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseCheckpointTest {
    @Test
    void startsInProposed() {
        RightOfUseCheckpoint item = RightOfUseCheckpoints.newRightOfUseCheckpoint("code-209", "label-415");
        assertEquals(RightOfUseCheckpointStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        RightOfUseCheckpoint item = RightOfUseCheckpoints.newRightOfUseCheckpoint("code-209", "label-415");
        try {
            item.moveTo(RightOfUseCheckpointStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseCheckpointStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RightOfUseCheckpoint item = RightOfUseCheckpoints.newRightOfUseCheckpoint("code-209", "label-415");
        item.setStatus(RightOfUseCheckpointStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseCheckpointStatus.PROPOSED), "move");
    }
}
