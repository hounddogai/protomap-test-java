package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingNexusRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingNexusRequestEngine engine = RollingNexusRequestEngines.defaultRollingNexusRequestEngine(Flags.newRegistry());
        RollingNexusRequest item = RollingNexusRequests.newRollingNexusRequest("code-557", "title-478");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
