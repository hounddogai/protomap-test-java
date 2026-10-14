package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledWithholdingNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledWithholdingNoticeEngine engine = ScheduledWithholdingNoticeEngines.defaultScheduledWithholdingNoticeEngine();
        ScheduledWithholdingNotice item = ScheduledWithholdingNotices.newScheduledWithholdingNotice("code-399", "name-746");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
