package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingVendorSpendVarianceTest {
    @Test
    void startsInProposed() {
        RollingVendorSpendVariance item = RollingVendorSpendVariances.newRollingVendorSpendVariance("code-378", "title-545");
        assertEquals(RollingVendorSpendVarianceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RollingVendorSpendVariance item = RollingVendorSpendVariances.newRollingVendorSpendVariance("code-378", "title-545");
        try {
            item.moveTo(RollingVendorSpendVarianceStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingVendorSpendVarianceStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingVendorSpendVariance item = RollingVendorSpendVariances.newRollingVendorSpendVariance("code-378", "title-545");
        item.setStatus(RollingVendorSpendVarianceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingVendorSpendVarianceStatus.PROPOSED), "move");
    }
}
