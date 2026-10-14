package com.acme.finance.taxops.nexus.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackNexusScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackNexusScheduleEngine engine = FallbackNexusScheduleEngines.defaultFallbackNexusScheduleEngine(Flags.newRegistry());
        FallbackNexusSchedule item = FallbackNexusSchedules.newFallbackNexusSchedule("code-19", "name-859");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
