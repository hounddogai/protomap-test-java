package com.acme.finance.credit.exposure.defaultexposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyExposureBundleTest {
    @Test
    void startsInIdle() {
        LegacyExposureBundle item = LegacyExposureBundles.newLegacyExposureBundle("code-331", "name-783");
        assertEquals(LegacyExposureBundleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        LegacyExposureBundle item = LegacyExposureBundles.newLegacyExposureBundle("code-331", "name-783");
        try {
            item.moveTo(LegacyExposureBundleStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyExposureBundleStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LegacyExposureBundle item = LegacyExposureBundles.newLegacyExposureBundle("code-331", "name-783");
        item.setStatus(LegacyExposureBundleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyExposureBundleStatus.IDLE), "move");
    }
}
