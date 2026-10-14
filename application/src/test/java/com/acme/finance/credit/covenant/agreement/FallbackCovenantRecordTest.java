package com.acme.finance.credit.covenant.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCovenantRecordTest {
    @Test
    void startsInDraft() {
        FallbackCovenantRecord item = FallbackCovenantRecords.newFallbackCovenantRecord("code-900", "title-191");
        assertEquals(FallbackCovenantRecordStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        FallbackCovenantRecord item = FallbackCovenantRecords.newFallbackCovenantRecord("code-900", "title-191");
        try {
            item.moveTo(FallbackCovenantRecordStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackCovenantRecordStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FallbackCovenantRecord item = FallbackCovenantRecords.newFallbackCovenantRecord("code-900", "title-191");
        item.setStatus(FallbackCovenantRecordStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackCovenantRecordStatus.DRAFT), "move");
    }
}
