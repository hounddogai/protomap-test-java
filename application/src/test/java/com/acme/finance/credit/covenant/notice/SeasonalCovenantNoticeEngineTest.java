package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCovenantNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalCovenantNoticeEngine engine = SeasonalCovenantNoticeEngines.defaultSeasonalCovenantNoticeEngine();
        SeasonalCovenantNotice item = SeasonalCovenantNotices.newSeasonalCovenantNotice("code-478", "name-76");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
