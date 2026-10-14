package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DistributionPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionPreferenceEngine engine = DistributionPreferenceEngines.defaultDistributionPreferenceEngine(Flags.newRegistry());
        DistributionPreference item = DistributionPreferences.newDistributionPreference("code-983", "label-175");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
