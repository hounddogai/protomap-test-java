package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackConsolidationTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackConsolidationTargetEngine engine = FallbackConsolidationTargetEngines.defaultFallbackConsolidationTargetEngine(Flags.newRegistry());
        FallbackConsolidationTarget item = FallbackConsolidationTargets.newFallbackConsolidationTarget("code-497", "title-928");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
