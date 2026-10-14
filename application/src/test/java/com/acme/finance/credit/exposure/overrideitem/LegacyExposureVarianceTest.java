package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyExposureVarianceTest {
    @Test
    void startsInCreated() {
        LegacyExposureVariance item = LegacyExposureVariances.newLegacyExposureVariance("code-83", "name-640");
        assertEquals(LegacyExposureVarianceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        LegacyExposureVariance item = LegacyExposureVariances.newLegacyExposureVariance("code-83", "name-640");
        try {
            item.moveTo(LegacyExposureVarianceStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyExposureVarianceStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LegacyExposureVariance item = LegacyExposureVariances.newLegacyExposureVariance("code-83", "name-640");
        item.setStatus(LegacyExposureVarianceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyExposureVarianceStatus.CREATED), "move");
    }
}
