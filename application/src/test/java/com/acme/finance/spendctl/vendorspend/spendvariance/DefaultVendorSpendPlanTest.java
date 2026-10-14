package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultVendorSpendPlanTest {
    @Test
    void startsInNew() {
        DefaultVendorSpendPlan item = DefaultVendorSpendPlans.newDefaultVendorSpendPlan("code-906", "title-167");
        assertEquals(DefaultVendorSpendPlanStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        DefaultVendorSpendPlan item = DefaultVendorSpendPlans.newDefaultVendorSpendPlan("code-906", "title-167");
        try {
            item.moveTo(DefaultVendorSpendPlanStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultVendorSpendPlanStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DefaultVendorSpendPlan item = DefaultVendorSpendPlans.newDefaultVendorSpendPlan("code-906", "title-167");
        item.setStatus(DefaultVendorSpendPlanStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultVendorSpendPlanStatus.NEW), "move");
    }
}
