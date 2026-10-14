package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnVarianceTest {
    @Test
    void startsInIdle() {
        PrimaryStatutoryReturnVariance item = PrimaryStatutoryReturnVariances.newPrimaryStatutoryReturnVariance("code-224", "label-774");
        assertEquals(PrimaryStatutoryReturnVarianceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PrimaryStatutoryReturnVariance item = PrimaryStatutoryReturnVariances.newPrimaryStatutoryReturnVariance("code-224", "label-774");
        try {
            item.moveTo(PrimaryStatutoryReturnVarianceStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryStatutoryReturnVarianceStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryStatutoryReturnVariance item = PrimaryStatutoryReturnVariances.newPrimaryStatutoryReturnVariance("code-224", "label-774");
        item.setStatus(PrimaryStatutoryReturnVarianceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryStatutoryReturnVarianceStatus.IDLE), "move");
    }
}
