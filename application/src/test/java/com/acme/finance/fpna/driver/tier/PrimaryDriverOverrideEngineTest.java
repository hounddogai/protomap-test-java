package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryDriverOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryDriverOverrideEngine engine = PrimaryDriverOverrideEngines.defaultPrimaryDriverOverrideEngine(Flags.newRegistry());
        PrimaryDriverOverride item = PrimaryDriverOverrides.newPrimaryDriverOverride("code-961", "label-102");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
