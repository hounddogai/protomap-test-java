package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledFilingNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledFilingNoticeEngine engine = ScheduledFilingNoticeEngines.defaultScheduledFilingNoticeEngine(Flags.newRegistry());
        ScheduledFilingNotice item = ScheduledFilingNotices.newScheduledFilingNotice("code-824", "label-857");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
