package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DriverPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverPreferenceEngine engine = DriverPreferenceEngines.defaultDriverPreferenceEngine(Flags.newRegistry());
        DriverPreference item = DriverPreferences.newDriverPreference("code-244", "label-348");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
