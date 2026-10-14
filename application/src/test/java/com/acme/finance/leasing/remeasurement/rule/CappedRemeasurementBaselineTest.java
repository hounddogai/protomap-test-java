package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedRemeasurementBaselineTest {
    @Test
    void startsInDraft() {
        CappedRemeasurementBaseline item = CappedRemeasurementBaselines.newCappedRemeasurementBaseline("code-694", "name-453");
        assertEquals(CappedRemeasurementBaselineStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        CappedRemeasurementBaseline item = CappedRemeasurementBaselines.newCappedRemeasurementBaseline("code-694", "name-453");
        try {
            item.moveTo(CappedRemeasurementBaselineStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedRemeasurementBaselineStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CappedRemeasurementBaseline item = CappedRemeasurementBaselines.newCappedRemeasurementBaseline("code-694", "name-453");
        item.setStatus(CappedRemeasurementBaselineStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedRemeasurementBaselineStatus.DRAFT), "move");
    }
}
