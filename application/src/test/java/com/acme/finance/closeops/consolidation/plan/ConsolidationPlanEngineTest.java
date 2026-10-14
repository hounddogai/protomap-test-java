package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ConsolidationPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationPlanEngine engine = ConsolidationPlanEngines.defaultConsolidationPlanEngine(Flags.newRegistry());
        ConsolidationPlan item = ConsolidationPlans.newConsolidationPlan("code-721", "title-698");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
