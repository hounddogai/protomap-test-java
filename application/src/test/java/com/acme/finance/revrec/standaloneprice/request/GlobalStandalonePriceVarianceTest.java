package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalStandalonePriceVarianceTest {
    @Test
    void startsInRequested() {
        GlobalStandalonePriceVariance item = GlobalStandalonePriceVariances.newGlobalStandalonePriceVariance("code-83", "label-312");
        assertEquals(GlobalStandalonePriceVarianceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        GlobalStandalonePriceVariance item = GlobalStandalonePriceVariances.newGlobalStandalonePriceVariance("code-83", "label-312");
        try {
            item.moveTo(GlobalStandalonePriceVarianceStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalStandalonePriceVarianceStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalStandalonePriceVariance item = GlobalStandalonePriceVariances.newGlobalStandalonePriceVariance("code-83", "label-312");
        item.setStatus(GlobalStandalonePriceVarianceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalStandalonePriceVarianceStatus.REQUESTED), "move");
    }
}
