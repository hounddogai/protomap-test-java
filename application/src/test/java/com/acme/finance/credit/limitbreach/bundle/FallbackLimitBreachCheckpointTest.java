package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackLimitBreachCheckpointTest {
    @Test
    void startsInRequested() {
        FallbackLimitBreachCheckpoint item = FallbackLimitBreachCheckpoints.newFallbackLimitBreachCheckpoint("code-774", "name-52");
        assertEquals(FallbackLimitBreachCheckpointStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        FallbackLimitBreachCheckpoint item = FallbackLimitBreachCheckpoints.newFallbackLimitBreachCheckpoint("code-774", "name-52");
        try {
            item.moveTo(FallbackLimitBreachCheckpointStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackLimitBreachCheckpointStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FallbackLimitBreachCheckpoint item = FallbackLimitBreachCheckpoints.newFallbackLimitBreachCheckpoint("code-774", "name-52");
        item.setStatus(FallbackLimitBreachCheckpointStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackLimitBreachCheckpointStatus.REQUESTED), "move");
    }
}
