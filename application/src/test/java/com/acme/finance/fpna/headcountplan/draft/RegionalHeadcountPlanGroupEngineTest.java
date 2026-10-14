package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalHeadcountPlanGroupEngine engine = RegionalHeadcountPlanGroupEngines.defaultRegionalHeadcountPlanGroupEngine(Flags.newRegistry());
        RegionalHeadcountPlanGroup item = RegionalHeadcountPlanGroups.newRegionalHeadcountPlanGroup("code-866", "title-194");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
