package com.acme.finance.credit.collateral.collateralbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCollateralRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyCollateralRequestEngine engine = LegacyCollateralRequestEngines.defaultLegacyCollateralRequestEngine();
        LegacyCollateralRequest item = LegacyCollateralRequests.newLegacyCollateralRequest("code-353", "name-271");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
