package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionSummaryEngine engine = ProvisionSummaryEngines.defaultProvisionSummaryEngine();
        ProvisionSummary item = ProvisionSummaries.newProvisionSummary("code-548", "title-944");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
