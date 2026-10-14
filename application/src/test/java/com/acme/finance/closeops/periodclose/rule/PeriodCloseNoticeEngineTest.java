package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PeriodCloseNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseNoticeEngine engine = PeriodCloseNoticeEngines.defaultPeriodCloseNoticeEngine(Flags.newRegistry());
        PeriodCloseNotice item = PeriodCloseNotices.newPeriodCloseNotice("code-313", "name-698");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
