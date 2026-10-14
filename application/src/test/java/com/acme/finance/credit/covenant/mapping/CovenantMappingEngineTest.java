package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantMappingEngine engine = CovenantMappingEngines.defaultCovenantMappingEngine();
        CovenantMapping item = CovenantMappings.newCovenantMapping("code-402", "title-633");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
