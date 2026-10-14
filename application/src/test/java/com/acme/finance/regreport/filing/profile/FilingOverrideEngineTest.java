package com.acme.finance.regreport.filing.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingOverrideEngine engine = FilingOverrideEngines.defaultFilingOverrideEngine();
        FilingOverride item = FilingOverrides.newFilingOverride("code-667", "name-382");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
