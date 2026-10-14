package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceVarianceTest {
    @Test
    void startsInPlanned() {
        StandalonePriceVariance item = StandalonePriceVariances.newStandalonePriceVariance("code-930", "label-483");
        assertEquals(StandalonePriceVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        StandalonePriceVariance item = StandalonePriceVariances.newStandalonePriceVariance("code-930", "label-483");
        try {
            item.moveTo(StandalonePriceVarianceStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceVarianceStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StandalonePriceVariance item = StandalonePriceVariances.newStandalonePriceVariance("code-930", "label-483");
        item.setStatus(StandalonePriceVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceVarianceStatus.PLANNED), "move");
    }
}
