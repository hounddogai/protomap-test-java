package com.acme.finance.taxops.taxreturn.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnBaselineTest {
    @Test
    void startsInIdle() {
        TaxReturnBaseline item = TaxReturnBaselines.newTaxReturnBaseline("code-816", "title-634");
        assertEquals(TaxReturnBaselineStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        TaxReturnBaseline item = TaxReturnBaselines.newTaxReturnBaseline("code-816", "title-634");
        try {
            item.moveTo(TaxReturnBaselineStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnBaselineStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TaxReturnBaseline item = TaxReturnBaselines.newTaxReturnBaseline("code-816", "title-634");
        item.setStatus(TaxReturnBaselineStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnBaselineStatus.IDLE), "move");
    }
}
