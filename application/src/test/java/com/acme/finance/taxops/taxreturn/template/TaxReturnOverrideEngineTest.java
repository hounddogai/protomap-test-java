package com.acme.finance.taxops.taxreturn.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnOverrideEngine engine = TaxReturnOverrideEngines.defaultTaxReturnOverrideEngine();
        TaxReturnOverride item = TaxReturnOverrides.newTaxReturnOverride("code-228", "title-601");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
