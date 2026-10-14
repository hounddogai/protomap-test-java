package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallMappingEngine engine = CapitalCallMappingEngines.defaultCapitalCallMappingEngine();
        CapitalCallMapping item = CapitalCallMappings.newCapitalCallMapping("code-87", "title-449");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
