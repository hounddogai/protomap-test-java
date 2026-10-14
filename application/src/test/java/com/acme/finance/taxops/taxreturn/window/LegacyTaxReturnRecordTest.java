package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnRecordTest {
    @Test
    void startsInRequested() {
        LegacyTaxReturnRecord item = LegacyTaxReturnRecords.newLegacyTaxReturnRecord("code-210", "title-776");
        assertEquals(LegacyTaxReturnRecordStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LegacyTaxReturnRecord item = LegacyTaxReturnRecords.newLegacyTaxReturnRecord("code-210", "title-776");
        try {
            item.moveTo(LegacyTaxReturnRecordStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyTaxReturnRecordStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LegacyTaxReturnRecord item = LegacyTaxReturnRecords.newLegacyTaxReturnRecord("code-210", "title-776");
        item.setStatus(LegacyTaxReturnRecordStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyTaxReturnRecordStatus.REQUESTED), "move");
    }
}
