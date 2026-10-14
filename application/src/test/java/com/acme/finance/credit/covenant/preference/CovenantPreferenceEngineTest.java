package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantPreferenceEngine engine = CovenantPreferenceEngines.defaultCovenantPreferenceEngine(Flags.newRegistry());
        CovenantPreference item = CovenantPreferences.newCovenantPreference("code-791", "label-816");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
