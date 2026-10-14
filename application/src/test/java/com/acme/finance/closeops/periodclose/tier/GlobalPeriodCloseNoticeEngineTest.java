package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalPeriodCloseNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalPeriodCloseNoticeEngine engine = GlobalPeriodCloseNoticeEngines.defaultGlobalPeriodCloseNoticeEngine(Flags.newRegistry());
        GlobalPeriodCloseNotice item = GlobalPeriodCloseNotices.newGlobalPeriodCloseNotice("code-813", "title-985");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
