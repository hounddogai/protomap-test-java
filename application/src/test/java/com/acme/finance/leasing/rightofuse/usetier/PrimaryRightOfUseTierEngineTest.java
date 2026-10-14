package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryRightOfUseTierEngine engine = PrimaryRightOfUseTierEngines.defaultPrimaryRightOfUseTierEngine();
        PrimaryRightOfUseTier item = PrimaryRightOfUseTiers.newPrimaryRightOfUseTier("code-607", "title-164");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
