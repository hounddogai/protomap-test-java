package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureBundleTest {
    @Test
    void startsInPlanned() {
        ExposureBundle item = ExposureBundles.newExposureBundle("code-969", "title-648");
        assertEquals(ExposureBundleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ExposureBundle item = ExposureBundles.newExposureBundle("code-969", "title-648");
        try {
            item.moveTo(ExposureBundleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureBundleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ExposureBundle item = ExposureBundles.newExposureBundle("code-969", "title-648");
        item.setStatus(ExposureBundleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureBundleStatus.PLANNED), "move");
    }
}
