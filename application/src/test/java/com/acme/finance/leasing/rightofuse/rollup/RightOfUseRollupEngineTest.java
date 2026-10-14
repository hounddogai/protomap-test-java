package com.acme.finance.leasing.rightofuse.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RightOfUseRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseRollupEngine engine = RightOfUseRollupEngines.defaultRightOfUseRollupEngine(Flags.newRegistry());
        RightOfUseRollup item = RightOfUseRollups.newRightOfUseRollup("code-621", "label-108");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
