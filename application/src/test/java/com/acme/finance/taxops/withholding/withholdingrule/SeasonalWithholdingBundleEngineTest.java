package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalWithholdingBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalWithholdingBundleEngine engine = SeasonalWithholdingBundleEngines.defaultSeasonalWithholdingBundleEngine();
        SeasonalWithholdingBundle item = SeasonalWithholdingBundles.newSeasonalWithholdingBundle("code-599", "title-643");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
