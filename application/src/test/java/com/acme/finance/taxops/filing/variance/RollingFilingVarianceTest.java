package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFilingVarianceTest {
    @Test
    void startsInProposed() {
        RollingFilingVariance item = RollingFilingVariances.newRollingFilingVariance("code-288", "label-319");
        assertEquals(RollingFilingVarianceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RollingFilingVariance item = RollingFilingVariances.newRollingFilingVariance("code-288", "label-319");
        try {
            item.moveTo(RollingFilingVarianceStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingFilingVarianceStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingFilingVariance item = RollingFilingVariances.newRollingFilingVariance("code-288", "label-319");
        item.setStatus(RollingFilingVarianceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingFilingVarianceStatus.PROPOSED), "move");
    }
}
