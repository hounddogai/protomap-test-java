package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRightOfUseRollupTest {
    @Test
    void startsInCreated() {
        ManualRightOfUseRollup item = ManualRightOfUseRollups.newManualRightOfUseRollup("code-18", "name-215");
        assertEquals(ManualRightOfUseRollupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ManualRightOfUseRollup item = ManualRightOfUseRollups.newManualRightOfUseRollup("code-18", "name-215");
        try {
            item.moveTo(ManualRightOfUseRollupStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualRightOfUseRollupStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualRightOfUseRollup item = ManualRightOfUseRollups.newManualRightOfUseRollup("code-18", "name-215");
        item.setStatus(ManualRightOfUseRollupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualRightOfUseRollupStatus.CREATED), "move");
    }
}
