package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingPreferenceEngine engine = FilingPreferenceEngines.defaultFilingPreferenceEngine(Flags.newRegistry());
        FilingPreference item = FilingPreferences.newFilingPreference("code-659", "label-421");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
