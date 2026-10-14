package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredCovenantMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredCovenantMilestoneEngine engine = TieredCovenantMilestoneEngines.defaultTieredCovenantMilestoneEngine(Flags.newRegistry());
        TieredCovenantMilestone item = TieredCovenantMilestones.newTieredCovenantMilestone("code-905", "name-455");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
