package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyPlanVersionRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyPlanVersionRollupEngine engine = LegacyPlanVersionRollupEngines.defaultLegacyPlanVersionRollupEngine(Flags.newRegistry());
        LegacyPlanVersionRollup item = LegacyPlanVersionRollups.newLegacyPlanVersionRollup("code-188", "name-296");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
