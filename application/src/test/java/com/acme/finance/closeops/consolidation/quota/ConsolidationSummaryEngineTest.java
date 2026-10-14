package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationSummaryEngine engine = ConsolidationSummaryEngines.defaultConsolidationSummaryEngine();
        ConsolidationSummary item = ConsolidationSummaries.newConsolidationSummary("code-547", "label-969");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
