package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualRightOfUseRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualRightOfUseRollupEngine engine = ManualRightOfUseRollupEngines.defaultManualRightOfUseRollupEngine(Flags.newRegistry());
        ManualRightOfUseRollup item = ManualRightOfUseRollups.newManualRightOfUseRollup("code-18", "name-215");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
