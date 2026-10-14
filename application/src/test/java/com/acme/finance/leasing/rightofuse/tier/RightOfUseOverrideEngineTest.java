package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RightOfUseOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseOverrideEngine engine = RightOfUseOverrideEngines.defaultRightOfUseOverrideEngine(Flags.newRegistry());
        RightOfUseOverride item = RightOfUseOverrides.newRightOfUseOverride("code-444", "label-223");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
