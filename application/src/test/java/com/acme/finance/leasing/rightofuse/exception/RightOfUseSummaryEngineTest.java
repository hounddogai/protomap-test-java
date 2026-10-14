package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RightOfUseSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseSummaryEngine engine = RightOfUseSummaryEngines.defaultRightOfUseSummaryEngine(Flags.newRegistry());
        RightOfUseSummary item = RightOfUseSummaries.newRightOfUseSummary("code-32", "name-222");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
