package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnProfileTest {
    @Test
    void startsInNew() {
        RegionalTaxReturnProfile item = RegionalTaxReturnProfiles.newRegionalTaxReturnProfile("code-703", "title-323");
        assertEquals(RegionalTaxReturnProfileStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RegionalTaxReturnProfile item = RegionalTaxReturnProfiles.newRegionalTaxReturnProfile("code-703", "title-323");
        try {
            item.moveTo(RegionalTaxReturnProfileStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalTaxReturnProfileStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RegionalTaxReturnProfile item = RegionalTaxReturnProfiles.newRegionalTaxReturnProfile("code-703", "title-323");
        item.setStatus(RegionalTaxReturnProfileStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalTaxReturnProfileStatus.NEW), "move");
    }
}
