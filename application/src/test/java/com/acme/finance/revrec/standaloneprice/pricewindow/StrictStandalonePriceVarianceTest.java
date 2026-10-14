package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictStandalonePriceVarianceTest {
    @Test
    void startsInIdle() {
        StrictStandalonePriceVariance item = StrictStandalonePriceVariances.newStrictStandalonePriceVariance("code-981", "name-309");
        assertEquals(StrictStandalonePriceVarianceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        StrictStandalonePriceVariance item = StrictStandalonePriceVariances.newStrictStandalonePriceVariance("code-981", "name-309");
        try {
            item.moveTo(StrictStandalonePriceVarianceStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictStandalonePriceVarianceStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictStandalonePriceVariance item = StrictStandalonePriceVariances.newStrictStandalonePriceVariance("code-981", "name-309");
        item.setStatus(StrictStandalonePriceVarianceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictStandalonePriceVarianceStatus.IDLE), "move");
    }
}
