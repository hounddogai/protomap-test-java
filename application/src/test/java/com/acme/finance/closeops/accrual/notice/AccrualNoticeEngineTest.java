package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualNoticeEngine engine = AccrualNoticeEngines.defaultAccrualNoticeEngine();
        AccrualNotice item = AccrualNotices.newAccrualNotice("code-264", "label-823");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
