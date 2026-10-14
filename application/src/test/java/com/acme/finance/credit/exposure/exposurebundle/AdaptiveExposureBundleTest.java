package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveExposureBundleTest {
    @Test
    void startsInCreated() {
        AdaptiveExposureBundle item = AdaptiveExposureBundles.newAdaptiveExposureBundle("code-593", "title-727");
        assertEquals(AdaptiveExposureBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AdaptiveExposureBundle item = AdaptiveExposureBundles.newAdaptiveExposureBundle("code-593", "title-727");
        try {
            item.moveTo(AdaptiveExposureBundleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveExposureBundleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveExposureBundle item = AdaptiveExposureBundles.newAdaptiveExposureBundle("code-593", "title-727");
        item.setStatus(AdaptiveExposureBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveExposureBundleStatus.CREATED), "move");
    }
}
