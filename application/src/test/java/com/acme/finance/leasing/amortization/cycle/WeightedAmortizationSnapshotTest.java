package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAmortizationSnapshotTest {
    @Test
    void startsInRequested() {
        WeightedAmortizationSnapshot item = WeightedAmortizationSnapshots.newWeightedAmortizationSnapshot("code-88", "name-979");
        assertEquals(WeightedAmortizationSnapshotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        WeightedAmortizationSnapshot item = WeightedAmortizationSnapshots.newWeightedAmortizationSnapshot("code-88", "name-979");
        try {
            item.moveTo(WeightedAmortizationSnapshotStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedAmortizationSnapshotStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        WeightedAmortizationSnapshot item = WeightedAmortizationSnapshots.newWeightedAmortizationSnapshot("code-88", "name-979");
        item.setStatus(WeightedAmortizationSnapshotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedAmortizationSnapshotStatus.REQUESTED), "move");
    }
}
