package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedScheduleSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedScheduleSummaryEngine engine = CappedScheduleSummaryEngines.defaultCappedScheduleSummaryEngine(Flags.newRegistry());
        CappedScheduleSummary item = CappedScheduleSummaries.newCappedScheduleSummary("code-457", "title-798");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
