package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultFilingThresholdTest {
    @Test
    void startsInProposed() {
        DefaultFilingThreshold item = DefaultFilingThresholds.newDefaultFilingThreshold("code-556", "title-195");
        assertEquals(DefaultFilingThresholdStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DefaultFilingThreshold item = DefaultFilingThresholds.newDefaultFilingThreshold("code-556", "title-195");
        try {
            item.moveTo(DefaultFilingThresholdStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultFilingThresholdStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DefaultFilingThreshold item = DefaultFilingThresholds.newDefaultFilingThreshold("code-556", "title-195");
        item.setStatus(DefaultFilingThresholdStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultFilingThresholdStatus.PROPOSED), "move");
    }
}
