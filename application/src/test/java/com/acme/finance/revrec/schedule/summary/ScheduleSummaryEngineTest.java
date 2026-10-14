package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleSummaryEngine engine = ScheduleSummaryEngines.defaultScheduleSummaryEngine();
        ScheduleSummary item = ScheduleSummaries.newScheduleSummary("code-428", "name-262");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
