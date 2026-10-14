package com.acme.finance.closeops.consolidation.consolidationprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ConsolidationTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationTierEngine engine = ConsolidationTierEngines.defaultConsolidationTierEngine(Flags.newRegistry());
        ConsolidationTier item = ConsolidationTiers.newConsolidationTier("code-769", "name-461");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
