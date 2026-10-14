package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingEstimateTest {
    @Test
    void startsInIdle() {
        WithholdingEstimate item = WithholdingEstimates.newWithholdingEstimate("code-824", "name-223");
        assertEquals(WithholdingEstimateStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        WithholdingEstimate item = WithholdingEstimates.newWithholdingEstimate("code-824", "name-223");
        try {
            item.moveTo(WithholdingEstimateStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingEstimateStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        WithholdingEstimate item = WithholdingEstimates.newWithholdingEstimate("code-824", "name-223");
        item.setStatus(WithholdingEstimateStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingEstimateStatus.IDLE), "move");
    }
}
