package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingVarianceTest {
    @Test
    void startsInProposed() {
        FilingVariance item = FilingVariances.newFilingVariance("code-907", "name-174");
        assertEquals(FilingVarianceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FilingVariance item = FilingVariances.newFilingVariance("code-907", "name-174");
        try {
            item.moveTo(FilingVarianceStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingVarianceStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingVariance item = FilingVariances.newFilingVariance("code-907", "name-174");
        item.setStatus(FilingVarianceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingVarianceStatus.PROPOSED), "move");
    }
}
