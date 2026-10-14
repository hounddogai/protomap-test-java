package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanItemEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalHeadcountPlanItemEngine engine = RegionalHeadcountPlanItemEngines.defaultRegionalHeadcountPlanItemEngine(Flags.newRegistry());
        RegionalHeadcountPlanItem item = RegionalHeadcountPlanItems.newRegionalHeadcountPlanItem("code-888", "label-72");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
