package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnProfileTest {
    @Test
    void startsInIdle() {
        TaxReturnProfile item = TaxReturnProfiles.newTaxReturnProfile("code-893", "name-507");
        assertEquals(TaxReturnProfileStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        TaxReturnProfile item = TaxReturnProfiles.newTaxReturnProfile("code-893", "name-507");
        try {
            item.moveTo(TaxReturnProfileStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnProfileStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TaxReturnProfile item = TaxReturnProfiles.newTaxReturnProfile("code-893", "name-507");
        item.setStatus(TaxReturnProfileStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnProfileStatus.IDLE), "move");
    }
}
