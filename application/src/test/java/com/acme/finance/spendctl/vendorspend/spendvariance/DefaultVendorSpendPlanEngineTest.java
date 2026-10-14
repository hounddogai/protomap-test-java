package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultVendorSpendPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultVendorSpendPlanEngine engine = DefaultVendorSpendPlanEngines.defaultDefaultVendorSpendPlanEngine();
        DefaultVendorSpendPlan item = DefaultVendorSpendPlans.newDefaultVendorSpendPlan("code-906", "title-167");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
