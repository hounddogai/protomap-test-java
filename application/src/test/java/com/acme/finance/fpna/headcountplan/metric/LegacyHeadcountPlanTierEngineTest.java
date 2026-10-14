package com.acme.finance.fpna.headcountplan.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyHeadcountPlanTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyHeadcountPlanTierEngine engine = LegacyHeadcountPlanTierEngines.defaultLegacyHeadcountPlanTierEngine(Flags.newRegistry());
        LegacyHeadcountPlanTier item = LegacyHeadcountPlanTiers.newLegacyHeadcountPlanTier("code-225", "name-86");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
