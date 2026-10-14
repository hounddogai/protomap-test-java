package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantVarianceTest {
    @Test
    void startsInIdle() {
        CovenantVariance item = CovenantVariances.newCovenantVariance("code-706", "title-307");
        assertEquals(CovenantVarianceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        CovenantVariance item = CovenantVariances.newCovenantVariance("code-706", "title-307");
        try {
            item.moveTo(CovenantVarianceStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantVarianceStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CovenantVariance item = CovenantVariances.newCovenantVariance("code-706", "title-307");
        item.setStatus(CovenantVarianceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantVarianceStatus.IDLE), "move");
    }
}
