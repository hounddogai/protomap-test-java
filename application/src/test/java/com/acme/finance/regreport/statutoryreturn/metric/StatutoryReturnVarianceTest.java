package com.acme.finance.regreport.statutoryreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnVarianceTest {
    @Test
    void startsInIdle() {
        StatutoryReturnVariance item = StatutoryReturnVariances.newStatutoryReturnVariance("code-586", "label-352");
        assertEquals(StatutoryReturnVarianceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        StatutoryReturnVariance item = StatutoryReturnVariances.newStatutoryReturnVariance("code-586", "label-352");
        try {
            item.moveTo(StatutoryReturnVarianceStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnVarianceStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StatutoryReturnVariance item = StatutoryReturnVariances.newStatutoryReturnVariance("code-586", "label-352");
        item.setStatus(StatutoryReturnVarianceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnVarianceStatus.IDLE), "move");
    }
}
