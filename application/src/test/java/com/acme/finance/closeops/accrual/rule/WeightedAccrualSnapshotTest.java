package com.acme.finance.closeops.accrual.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAccrualSnapshotTest {
    @Test
    void startsInPlanned() {
        WeightedAccrualSnapshot item = WeightedAccrualSnapshots.newWeightedAccrualSnapshot("code-529", "label-470");
        assertEquals(WeightedAccrualSnapshotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        WeightedAccrualSnapshot item = WeightedAccrualSnapshots.newWeightedAccrualSnapshot("code-529", "label-470");
        try {
            item.moveTo(WeightedAccrualSnapshotStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedAccrualSnapshotStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedAccrualSnapshot item = WeightedAccrualSnapshots.newWeightedAccrualSnapshot("code-529", "label-470");
        item.setStatus(WeightedAccrualSnapshotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedAccrualSnapshotStatus.PLANNED), "move");
    }
}
