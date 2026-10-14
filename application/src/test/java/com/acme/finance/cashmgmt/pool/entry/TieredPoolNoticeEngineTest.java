package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredPoolNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredPoolNoticeEngine engine = TieredPoolNoticeEngines.defaultTieredPoolNoticeEngine(Flags.newRegistry());
        TieredPoolNotice item = TieredPoolNotices.newTieredPoolNotice("code-334", "name-332");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
