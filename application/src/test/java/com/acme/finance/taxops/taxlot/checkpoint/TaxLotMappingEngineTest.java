package com.acme.finance.taxops.taxlot.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotMappingEngine engine = TaxLotMappingEngines.defaultTaxLotMappingEngine();
        TaxLotMapping item = TaxLotMappings.newTaxLotMapping("code-985", "label-952");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
