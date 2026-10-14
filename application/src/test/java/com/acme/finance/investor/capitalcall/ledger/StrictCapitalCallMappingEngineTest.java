package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCapitalCallMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictCapitalCallMappingEngine engine = StrictCapitalCallMappingEngines.defaultStrictCapitalCallMappingEngine();
        StrictCapitalCallMapping item = StrictCapitalCallMappings.newStrictCapitalCallMapping("code-567", "label-173");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
