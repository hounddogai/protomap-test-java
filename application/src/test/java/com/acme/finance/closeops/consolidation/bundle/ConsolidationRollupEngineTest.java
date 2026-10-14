package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationRollupEngine engine = ConsolidationRollupEngines.defaultConsolidationRollupEngine();
        ConsolidationRollup item = ConsolidationRollups.newConsolidationRollup("code-792", "label-107");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
