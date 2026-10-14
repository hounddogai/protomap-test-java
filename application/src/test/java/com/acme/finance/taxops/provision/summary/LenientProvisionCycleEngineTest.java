package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientProvisionCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientProvisionCycleEngine engine = LenientProvisionCycleEngines.defaultLenientProvisionCycleEngine(Flags.newRegistry());
        LenientProvisionCycle item = LenientProvisionCycles.newLenientProvisionCycle("code-433", "name-763");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
