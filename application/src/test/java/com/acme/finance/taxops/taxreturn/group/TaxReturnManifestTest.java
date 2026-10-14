package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnManifestTest {
    @Test
    void startsInIdle() {
        TaxReturnManifest item = TaxReturnManifests.newTaxReturnManifest("code-871", "name-280");
        assertEquals(TaxReturnManifestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        TaxReturnManifest item = TaxReturnManifests.newTaxReturnManifest("code-871", "name-280");
        try {
            item.moveTo(TaxReturnManifestStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnManifestStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TaxReturnManifest item = TaxReturnManifests.newTaxReturnManifest("code-871", "name-280");
        item.setStatus(TaxReturnManifestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnManifestStatus.IDLE), "move");
    }
}
