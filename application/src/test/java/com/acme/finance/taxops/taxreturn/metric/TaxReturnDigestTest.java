package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnDigestTest {
    @Test
    void startsInIdle() {
        TaxReturnDigest item = TaxReturnDigests.newTaxReturnDigest("code-338", "name-13");
        assertEquals(TaxReturnDigestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        TaxReturnDigest item = TaxReturnDigests.newTaxReturnDigest("code-338", "name-13");
        try {
            item.moveTo(TaxReturnDigestStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnDigestStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TaxReturnDigest item = TaxReturnDigests.newTaxReturnDigest("code-338", "name-13");
        item.setStatus(TaxReturnDigestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnDigestStatus.IDLE), "move");
    }
}
