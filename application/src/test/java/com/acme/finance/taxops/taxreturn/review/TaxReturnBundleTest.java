package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnBundleTest {
    @Test
    void startsInIdle() {
        TaxReturnBundle item = TaxReturnBundles.newTaxReturnBundle("code-542", "label-55");
        assertEquals(TaxReturnBundleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        TaxReturnBundle item = TaxReturnBundles.newTaxReturnBundle("code-542", "label-55");
        try {
            item.moveTo(TaxReturnBundleStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnBundleStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TaxReturnBundle item = TaxReturnBundles.newTaxReturnBundle("code-542", "label-55");
        item.setStatus(TaxReturnBundleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnBundleStatus.IDLE), "move");
    }
}
