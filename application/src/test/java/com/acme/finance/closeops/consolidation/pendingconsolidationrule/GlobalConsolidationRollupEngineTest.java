package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalConsolidationRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalConsolidationRollupEngine engine = GlobalConsolidationRollupEngines.defaultGlobalConsolidationRollupEngine(Flags.newRegistry());
        GlobalConsolidationRollup item = GlobalConsolidationRollups.newGlobalConsolidationRollup("code-194", "title-918");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
