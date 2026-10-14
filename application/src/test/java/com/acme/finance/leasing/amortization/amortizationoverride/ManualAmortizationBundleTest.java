package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAmortizationBundleTest {
    @Test
    void startsInNew() {
        ManualAmortizationBundle item = ManualAmortizationBundles.newManualAmortizationBundle("code-85", "title-309");
        assertEquals(ManualAmortizationBundleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        ManualAmortizationBundle item = ManualAmortizationBundles.newManualAmortizationBundle("code-85", "title-309");
        try {
            item.moveTo(ManualAmortizationBundleStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualAmortizationBundleStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualAmortizationBundle item = ManualAmortizationBundles.newManualAmortizationBundle("code-85", "title-309");
        item.setStatus(ManualAmortizationBundleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualAmortizationBundleStatus.NEW), "move");
    }
}
