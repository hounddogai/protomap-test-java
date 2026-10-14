package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureVarianceTest {
    @Test
    void startsInProposed() {
        ExposureVariance item = ExposureVariances.newExposureVariance("code-613", "label-881");
        assertEquals(ExposureVarianceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ExposureVariance item = ExposureVariances.newExposureVariance("code-613", "label-881");
        try {
            item.moveTo(ExposureVarianceStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureVarianceStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ExposureVariance item = ExposureVariances.newExposureVariance("code-613", "label-881");
        item.setStatus(ExposureVarianceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureVarianceStatus.PROPOSED), "move");
    }
}
