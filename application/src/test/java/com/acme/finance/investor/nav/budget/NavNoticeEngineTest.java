package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NavNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavNoticeEngine engine = NavNoticeEngines.defaultNavNoticeEngine(Flags.newRegistry());
        NavNotice item = NavNotices.newNavNotice("code-481", "label-553");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
