package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralCheckpointTest {
    @Test
    void startsInCreated() {
        CollateralCheckpoint item = CollateralCheckpoints.newCollateralCheckpoint("code-348", "name-615");
        assertEquals(CollateralCheckpointStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CollateralCheckpoint item = CollateralCheckpoints.newCollateralCheckpoint("code-348", "name-615");
        try {
            item.moveTo(CollateralCheckpointStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralCheckpointStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CollateralCheckpoint item = CollateralCheckpoints.newCollateralCheckpoint("code-348", "name-615");
        item.setStatus(CollateralCheckpointStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralCheckpointStatus.CREATED), "move");
    }
}
