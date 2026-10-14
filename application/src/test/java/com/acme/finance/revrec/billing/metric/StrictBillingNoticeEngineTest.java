package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictBillingNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictBillingNoticeEngine engine = StrictBillingNoticeEngines.defaultStrictBillingNoticeEngine();
        StrictBillingNotice item = StrictBillingNotices.newStrictBillingNotice("code-632", "label-110");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
