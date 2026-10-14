package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingWithholdingThresholdTest {
    @Test
    void startsInProposed() {
        RollingWithholdingThreshold item = RollingWithholdingThresholds.newRollingWithholdingThreshold("code-300", "name-3");
        assertEquals(RollingWithholdingThresholdStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RollingWithholdingThreshold item = RollingWithholdingThresholds.newRollingWithholdingThreshold("code-300", "name-3");
        try {
            item.moveTo(RollingWithholdingThresholdStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingWithholdingThresholdStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingWithholdingThreshold item = RollingWithholdingThresholds.newRollingWithholdingThreshold("code-300", "name-3");
        item.setStatus(RollingWithholdingThresholdStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingWithholdingThresholdStatus.PROPOSED), "move");
    }
}
