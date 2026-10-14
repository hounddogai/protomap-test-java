package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedBankStatementSnapshotTest {
    @Test
    void startsInCreated() {
        WeightedBankStatementSnapshot item = WeightedBankStatementSnapshots.newWeightedBankStatementSnapshot("code-634", "label-377");
        assertEquals(WeightedBankStatementSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        WeightedBankStatementSnapshot item = WeightedBankStatementSnapshots.newWeightedBankStatementSnapshot("code-634", "label-377");
        try {
            item.moveTo(WeightedBankStatementSnapshotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedBankStatementSnapshotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WeightedBankStatementSnapshot item = WeightedBankStatementSnapshots.newWeightedBankStatementSnapshot("code-634", "label-377");
        item.setStatus(WeightedBankStatementSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedBankStatementSnapshotStatus.CREATED), "move");
    }
}
