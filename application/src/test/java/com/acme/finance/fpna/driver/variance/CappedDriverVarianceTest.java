package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDriverVarianceTest {
    @Test
    void startsInPlanned() {
        CappedDriverVariance item = CappedDriverVariances.newCappedDriverVariance("code-393", "label-773");
        assertEquals(CappedDriverVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        CappedDriverVariance item = CappedDriverVariances.newCappedDriverVariance("code-393", "label-773");
        try {
            item.moveTo(CappedDriverVarianceStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedDriverVarianceStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CappedDriverVariance item = CappedDriverVariances.newCappedDriverVariance("code-393", "label-773");
        item.setStatus(CappedDriverVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedDriverVarianceStatus.PLANNED), "move");
    }
}
