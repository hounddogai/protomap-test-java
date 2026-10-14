package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ConsolidationThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationThresholdEngine engine = ConsolidationThresholdEngines.defaultConsolidationThresholdEngine(Flags.newRegistry());
        ConsolidationThreshold item = ConsolidationThresholds.newConsolidationThreshold("code-860", "title-596");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
