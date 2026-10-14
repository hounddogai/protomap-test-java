package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceBaselineTest {
    @Test
    void startsInRequested() {
        VarianceBaseline item = VarianceBaselines.newVarianceBaseline("code-309", "label-942");
        assertEquals(VarianceBaselineStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        VarianceBaseline item = VarianceBaselines.newVarianceBaseline("code-309", "label-942");
        try {
            item.moveTo(VarianceBaselineStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceBaselineStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        VarianceBaseline item = VarianceBaselines.newVarianceBaseline("code-309", "label-942");
        item.setStatus(VarianceBaselineStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceBaselineStatus.REQUESTED), "move");
    }
}
