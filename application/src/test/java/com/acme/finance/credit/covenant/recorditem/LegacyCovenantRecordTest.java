package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCovenantRecordTest {
    @Test
    void startsInProposed() {
        LegacyCovenantRecord item = LegacyCovenantRecords.newLegacyCovenantRecord("code-84", "title-423");
        assertEquals(LegacyCovenantRecordStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LegacyCovenantRecord item = LegacyCovenantRecords.newLegacyCovenantRecord("code-84", "title-423");
        try {
            item.moveTo(LegacyCovenantRecordStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyCovenantRecordStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LegacyCovenantRecord item = LegacyCovenantRecords.newLegacyCovenantRecord("code-84", "title-423");
        item.setStatus(LegacyCovenantRecordStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyCovenantRecordStatus.PROPOSED), "move");
    }
}
