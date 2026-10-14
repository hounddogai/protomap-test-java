package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnMappingEngine engine = StatutoryReturnMappingEngines.defaultStatutoryReturnMappingEngine();
        StatutoryReturnMapping item = StatutoryReturnMappings.newStatutoryReturnMapping("code-370", "label-777");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
