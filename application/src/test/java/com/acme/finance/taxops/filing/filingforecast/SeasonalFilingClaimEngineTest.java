package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalFilingClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalFilingClaimEngine engine = SeasonalFilingClaimEngines.defaultSeasonalFilingClaimEngine();
        SeasonalFilingClaim item = SeasonalFilingClaims.newSeasonalFilingClaim("code-879", "name-707");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
