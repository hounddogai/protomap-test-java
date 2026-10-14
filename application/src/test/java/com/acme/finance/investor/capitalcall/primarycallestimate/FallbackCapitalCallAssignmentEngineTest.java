package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackCapitalCallAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackCapitalCallAssignmentEngine engine = FallbackCapitalCallAssignmentEngines.defaultFallbackCapitalCallAssignmentEngine(Flags.newRegistry());
        FallbackCapitalCallAssignment item = FallbackCapitalCallAssignments.newFallbackCapitalCallAssignment("code-632", "title-300");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
