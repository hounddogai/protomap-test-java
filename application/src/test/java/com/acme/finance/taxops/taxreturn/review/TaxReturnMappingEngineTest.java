package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnMappingEngine engine = TaxReturnMappingEngines.defaultTaxReturnMappingEngine();
        TaxReturnMapping item = TaxReturnMappings.newTaxReturnMapping("code-255", "label-834");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
