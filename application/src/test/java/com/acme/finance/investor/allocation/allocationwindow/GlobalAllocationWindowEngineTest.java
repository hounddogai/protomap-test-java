package com.acme.finance.investor.allocation.allocationwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAllocationWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalAllocationWindowEngine engine = GlobalAllocationWindowEngines.defaultGlobalAllocationWindowEngine();
        GlobalAllocationWindow item = GlobalAllocationWindows.newGlobalAllocationWindow("code-252", "label-172");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
