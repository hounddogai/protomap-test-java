package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingBankStatementRollupTest {
    @Test
    void startsInIdle() {
        PendingBankStatementRollup item = PendingBankStatementRollups.newPendingBankStatementRollup("code-380", "label-117");
        assertEquals(PendingBankStatementRollupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        PendingBankStatementRollup item = PendingBankStatementRollups.newPendingBankStatementRollup("code-380", "label-117");
        try {
            item.moveTo(PendingBankStatementRollupStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingBankStatementRollupStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PendingBankStatementRollup item = PendingBankStatementRollups.newPendingBankStatementRollup("code-380", "label-117");
        item.setStatus(PendingBankStatementRollupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingBankStatementRollupStatus.IDLE), "move");
    }
}
