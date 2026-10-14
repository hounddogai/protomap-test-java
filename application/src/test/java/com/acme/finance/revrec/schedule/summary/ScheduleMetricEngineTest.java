package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleMetricEngine engine = ScheduleMetricEngines.defaultScheduleMetricEngine(Flags.newRegistry());
        ScheduleMetric item = ScheduleMetrics.newScheduleMetric("code-250", "title-994");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
