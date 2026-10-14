package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredStatutoryReturnVarianceTest {
    @Test
    void startsInPlanned() {
        TieredStatutoryReturnVariance item = TieredStatutoryReturnVariances.newTieredStatutoryReturnVariance("code-661", "title-164");
        assertEquals(TieredStatutoryReturnVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        TieredStatutoryReturnVariance item = TieredStatutoryReturnVariances.newTieredStatutoryReturnVariance("code-661", "title-164");
        try {
            item.moveTo(TieredStatutoryReturnVarianceStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredStatutoryReturnVarianceStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TieredStatutoryReturnVariance item = TieredStatutoryReturnVariances.newTieredStatutoryReturnVariance("code-661", "title-164");
        item.setStatus(TieredStatutoryReturnVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredStatutoryReturnVarianceStatus.PLANNED), "move");
    }
}
