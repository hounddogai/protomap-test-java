package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientReceiptVarianceTest {
    @Test
    void startsInOpen() {
        LenientReceiptVariance item = LenientReceiptVariances.newLenientReceiptVariance("code-197", "name-696");
        assertEquals(LenientReceiptVarianceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        LenientReceiptVariance item = LenientReceiptVariances.newLenientReceiptVariance("code-197", "name-696");
        try {
            item.moveTo(LenientReceiptVarianceStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientReceiptVarianceStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LenientReceiptVariance item = LenientReceiptVariances.newLenientReceiptVariance("code-197", "name-696");
        item.setStatus(LenientReceiptVarianceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientReceiptVarianceStatus.OPEN), "move");
    }
}
