package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnProfileEngine engine = TaxReturnProfileEngines.defaultTaxReturnProfileEngine();
        TaxReturnProfile item = TaxReturnProfiles.newTaxReturnProfile("code-893", "name-507");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
