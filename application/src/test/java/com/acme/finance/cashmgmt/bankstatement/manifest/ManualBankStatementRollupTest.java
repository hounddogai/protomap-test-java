package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualBankStatementRollupTest {
    @Test
    void startsInNew() {
        ManualBankStatementRollup item = ManualBankStatementRollups.newManualBankStatementRollup("code-697", "name-423");
        assertEquals(ManualBankStatementRollupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ManualBankStatementRollup item = ManualBankStatementRollups.newManualBankStatementRollup("code-697", "name-423");
        try {
            item.moveTo(ManualBankStatementRollupStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualBankStatementRollupStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualBankStatementRollup item = ManualBankStatementRollups.newManualBankStatementRollup("code-697", "name-423");
        item.setStatus(ManualBankStatementRollupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualBankStatementRollupStatus.NEW), "move");
    }
}
