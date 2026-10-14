package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveBankStatementRecordTest {
    @Test
    void startsInIdle() {
        AdaptiveBankStatementRecord item = AdaptiveBankStatementRecords.newAdaptiveBankStatementRecord("code-824", "name-846");
        assertEquals(AdaptiveBankStatementRecordStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        AdaptiveBankStatementRecord item = AdaptiveBankStatementRecords.newAdaptiveBankStatementRecord("code-824", "name-846");
        try {
            item.moveTo(AdaptiveBankStatementRecordStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveBankStatementRecordStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AdaptiveBankStatementRecord item = AdaptiveBankStatementRecords.newAdaptiveBankStatementRecord("code-824", "name-846");
        item.setStatus(AdaptiveBankStatementRecordStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveBankStatementRecordStatus.IDLE), "move");
    }
}
