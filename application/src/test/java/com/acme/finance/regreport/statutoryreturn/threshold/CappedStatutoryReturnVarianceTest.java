package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedStatutoryReturnVarianceTest {
    @Test
    void startsInProposed() {
        CappedStatutoryReturnVariance item = CappedStatutoryReturnVariances.newCappedStatutoryReturnVariance("code-701", "label-731");
        assertEquals(CappedStatutoryReturnVarianceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        CappedStatutoryReturnVariance item = CappedStatutoryReturnVariances.newCappedStatutoryReturnVariance("code-701", "label-731");
        try {
            item.moveTo(CappedStatutoryReturnVarianceStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedStatutoryReturnVarianceStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedStatutoryReturnVariance item = CappedStatutoryReturnVariances.newCappedStatutoryReturnVariance("code-701", "label-731");
        item.setStatus(CappedStatutoryReturnVarianceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedStatutoryReturnVarianceStatus.PROPOSED), "move");
    }
}
