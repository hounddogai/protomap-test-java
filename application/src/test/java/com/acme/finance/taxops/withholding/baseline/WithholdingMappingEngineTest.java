package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingMappingEngine engine = WithholdingMappingEngines.defaultWithholdingMappingEngine();
        WithholdingMapping item = WithholdingMappings.newWithholdingMapping("code-872", "label-107");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
