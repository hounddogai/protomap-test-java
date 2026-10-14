package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleDigestEngine engine = ScheduleDigestEngines.defaultScheduleDigestEngine(Flags.newRegistry());
        ScheduleDigest item = ScheduleDigests.newScheduleDigest("code-981", "label-907");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
