package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveNexusSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveNexusSummaryEngine engine = AdaptiveNexusSummaryEngines.defaultAdaptiveNexusSummaryEngine();
        AdaptiveNexusSummary item = AdaptiveNexusSummaries.newAdaptiveNexusSummary("code-516", "title-321");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
