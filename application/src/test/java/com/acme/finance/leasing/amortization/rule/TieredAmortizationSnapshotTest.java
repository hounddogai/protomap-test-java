package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAmortizationSnapshotTest {
    @Test
    void startsInProposed() {
        TieredAmortizationSnapshot item = TieredAmortizationSnapshots.newTieredAmortizationSnapshot("code-635", "name-135");
        assertEquals(TieredAmortizationSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        TieredAmortizationSnapshot item = TieredAmortizationSnapshots.newTieredAmortizationSnapshot("code-635", "name-135");
        try {
            item.moveTo(TieredAmortizationSnapshotStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredAmortizationSnapshotStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TieredAmortizationSnapshot item = TieredAmortizationSnapshots.newTieredAmortizationSnapshot("code-635", "name-135");
        item.setStatus(TieredAmortizationSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredAmortizationSnapshotStatus.PROPOSED), "move");
    }
}
