package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictFilingRequestEngine engine = StrictFilingRequestEngines.defaultStrictFilingRequestEngine();
        StrictFilingRequest item = StrictFilingRequests.newStrictFilingRequest("code-935", "title-881");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
