package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingSweepNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingSweepNoticeEngine engine = PendingSweepNoticeEngines.defaultPendingSweepNoticeEngine(Flags.newRegistry());
        PendingSweepNotice item = PendingSweepNotices.newPendingSweepNotice("code-765", "name-39");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
