package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalPlanVersionPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalPlanVersionPreferenceEngine engine = GlobalPlanVersionPreferenceEngines.defaultGlobalPlanVersionPreferenceEngine(Flags.newRegistry());
        GlobalPlanVersionPreference item = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference("code-779", "name-622");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
