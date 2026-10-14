package com.acme.finance.leasing.renewal.renewaldraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RenewalPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalPreferenceEngine engine = RenewalPreferenceEngines.defaultRenewalPreferenceEngine(Flags.newRegistry());
        RenewalPreference item = RenewalPreferences.newRenewalPreference("code-593", "name-603");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
