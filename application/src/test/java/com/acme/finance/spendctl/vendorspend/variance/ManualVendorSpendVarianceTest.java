package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualVendorSpendVarianceTest {
    @Test
    void startsInNew() {
        ManualVendorSpendVariance item = ManualVendorSpendVariances.newManualVendorSpendVariance("code-276", "title-390");
        assertEquals(ManualVendorSpendVarianceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ManualVendorSpendVariance item = ManualVendorSpendVariances.newManualVendorSpendVariance("code-276", "title-390");
        try {
            item.moveTo(ManualVendorSpendVarianceStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualVendorSpendVarianceStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualVendorSpendVariance item = ManualVendorSpendVariances.newManualVendorSpendVariance("code-276", "title-390");
        item.setStatus(ManualVendorSpendVarianceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualVendorSpendVarianceStatus.NEW), "move");
    }
}
