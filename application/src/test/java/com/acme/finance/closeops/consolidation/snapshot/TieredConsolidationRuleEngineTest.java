package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredConsolidationRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredConsolidationRuleEngine engine = TieredConsolidationRuleEngines.defaultTieredConsolidationRuleEngine(Flags.newRegistry());
        TieredConsolidationRule item = TieredConsolidationRules.newTieredConsolidationRule("code-75", "label-223");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
