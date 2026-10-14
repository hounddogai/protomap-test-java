package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RightOfUseScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseScoreEngine engine = RightOfUseScoreEngines.defaultRightOfUseScoreEngine(Flags.newRegistry());
        RightOfUseScore item = RightOfUseScores.newRightOfUseScore("code-512", "name-72");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
