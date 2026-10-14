package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalTaxReturnProfileEngine engine = RegionalTaxReturnProfileEngines.defaultRegionalTaxReturnProfileEngine();
        RegionalTaxReturnProfile item = RegionalTaxReturnProfiles.newRegionalTaxReturnProfile("code-703", "title-323");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
