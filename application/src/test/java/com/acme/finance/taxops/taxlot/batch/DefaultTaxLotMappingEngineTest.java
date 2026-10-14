package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxLotMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultTaxLotMappingEngine engine = DefaultTaxLotMappingEngines.defaultDefaultTaxLotMappingEngine();
        DefaultTaxLotMapping item = DefaultTaxLotMappings.newDefaultTaxLotMapping("code-953", "name-568");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
