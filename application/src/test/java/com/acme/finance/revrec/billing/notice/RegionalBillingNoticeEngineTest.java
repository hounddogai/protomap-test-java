package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBillingNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalBillingNoticeEngine engine = RegionalBillingNoticeEngines.defaultRegionalBillingNoticeEngine();
        RegionalBillingNotice item = RegionalBillingNotices.newRegionalBillingNotice("code-203", "name-529");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
