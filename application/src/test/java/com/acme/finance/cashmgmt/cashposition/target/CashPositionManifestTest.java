package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionManifestTest {
    @Test
    void startsInCreated() {
        CashPositionManifest item = CashPositionManifests.newCashPositionManifest("code-230", "name-197");
        assertEquals(CashPositionManifestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CashPositionManifest item = CashPositionManifests.newCashPositionManifest("code-230", "name-197");
        try {
            item.moveTo(CashPositionManifestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionManifestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CashPositionManifest item = CashPositionManifests.newCashPositionManifest("code-230", "name-197");
        item.setStatus(CashPositionManifestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionManifestStatus.CREATED), "move");
    }
}
