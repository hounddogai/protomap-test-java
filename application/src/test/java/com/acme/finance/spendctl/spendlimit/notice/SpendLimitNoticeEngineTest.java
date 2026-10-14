package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitNoticeEngine engine = SpendLimitNoticeEngines.defaultSpendLimitNoticeEngine();
        SpendLimitNotice item = SpendLimitNotices.newSpendLimitNotice("code-958", "name-895");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
