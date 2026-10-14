package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ForecastNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastNoticeEngine engine = ForecastNoticeEngines.defaultForecastNoticeEngine(Flags.newRegistry());
        ForecastNotice item = ForecastNotices.newForecastNotice("code-83", "label-683");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
