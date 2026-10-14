package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultNexusThresholdTest {
    @Test
    void startsInPlanned() {
        DefaultNexusThreshold item = DefaultNexusThresholds.newDefaultNexusThreshold("code-591", "label-764");
        assertEquals(DefaultNexusThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        DefaultNexusThreshold item = DefaultNexusThresholds.newDefaultNexusThreshold("code-591", "label-764");
        try {
            item.moveTo(DefaultNexusThresholdStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultNexusThresholdStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DefaultNexusThreshold item = DefaultNexusThresholds.newDefaultNexusThreshold("code-591", "label-764");
        item.setStatus(DefaultNexusThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultNexusThresholdStatus.PLANNED), "move");
    }
}
