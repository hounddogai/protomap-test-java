package com.acme.finance.fpna.variance.variancegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVarianceGroupTest {
    @Test
    void startsInIdle() {
        PrimaryVarianceGroup item = PrimaryVarianceGroups.newPrimaryVarianceGroup("code-303", "title-668");
        assertEquals(PrimaryVarianceGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PrimaryVarianceGroup item = PrimaryVarianceGroups.newPrimaryVarianceGroup("code-303", "title-668");
        try {
            item.moveTo(PrimaryVarianceGroupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryVarianceGroupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryVarianceGroup item = PrimaryVarianceGroups.newPrimaryVarianceGroup("code-303", "title-668");
        item.setStatus(PrimaryVarianceGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryVarianceGroupStatus.IDLE), "move");
    }
}
