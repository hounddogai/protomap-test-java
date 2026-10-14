package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SchedulePreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SchedulePreferenceEngine engine = SchedulePreferenceEngines.defaultSchedulePreferenceEngine(Flags.newRegistry());
        SchedulePreference item = SchedulePreferences.newSchedulePreference("code-65", "title-399");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
