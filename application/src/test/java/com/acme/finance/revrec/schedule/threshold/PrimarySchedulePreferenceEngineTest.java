package com.acme.finance.revrec.schedule.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimarySchedulePreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimarySchedulePreferenceEngine engine = PrimarySchedulePreferenceEngines.defaultPrimarySchedulePreferenceEngine(Flags.newRegistry());
        PrimarySchedulePreference item = PrimarySchedulePreferences.newPrimarySchedulePreference("code-879", "title-394");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
