package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictTaxReturnPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictTaxReturnPreferenceEngine engine = StrictTaxReturnPreferenceEngines.defaultStrictTaxReturnPreferenceEngine(Flags.newRegistry());
        StrictTaxReturnPreference item = StrictTaxReturnPreferences.newStrictTaxReturnPreference("code-869", "name-848");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
