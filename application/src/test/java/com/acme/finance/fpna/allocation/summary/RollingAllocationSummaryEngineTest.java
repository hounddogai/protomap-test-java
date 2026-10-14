package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingAllocationSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingAllocationSummaryEngine engine = RollingAllocationSummaryEngines.defaultRollingAllocationSummaryEngine();
        RollingAllocationSummary item = RollingAllocationSummaries.newRollingAllocationSummary("code-548", "label-310");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
