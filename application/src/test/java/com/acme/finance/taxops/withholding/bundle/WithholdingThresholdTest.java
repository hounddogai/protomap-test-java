package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingThresholdTest {
    @Test
    void startsInPlanned() {
        WithholdingThreshold item = WithholdingThresholds.newWithholdingThreshold("code-174", "label-279");
        assertEquals(WithholdingThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        WithholdingThreshold item = WithholdingThresholds.newWithholdingThreshold("code-174", "label-279");
        try {
            item.moveTo(WithholdingThresholdStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingThresholdStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WithholdingThreshold item = WithholdingThresholds.newWithholdingThreshold("code-174", "label-279");
        item.setStatus(WithholdingThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingThresholdStatus.PLANNED), "move");
    }
}
