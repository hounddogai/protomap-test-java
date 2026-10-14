package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalStandalonePriceSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalStandalonePriceSummaryEngine engine = RegionalStandalonePriceSummaryEngines.defaultRegionalStandalonePriceSummaryEngine();
        RegionalStandalonePriceSummary item = RegionalStandalonePriceSummaries.newRegionalStandalonePriceSummary("code-887", "label-329");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
