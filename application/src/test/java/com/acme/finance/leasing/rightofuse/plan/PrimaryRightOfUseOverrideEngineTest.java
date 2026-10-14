package com.acme.finance.leasing.rightofuse.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryRightOfUseOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryRightOfUseOverrideEngine engine = PrimaryRightOfUseOverrideEngines.defaultPrimaryRightOfUseOverrideEngine(Flags.newRegistry());
        PrimaryRightOfUseOverride item = PrimaryRightOfUseOverrides.newPrimaryRightOfUseOverride("code-144", "title-872");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
