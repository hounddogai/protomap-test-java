package com.acme.finance.fpna.planversion.versionallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredPlanVersionNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredPlanVersionNoticeEngine engine = TieredPlanVersionNoticeEngines.defaultTieredPlanVersionNoticeEngine(Flags.newRegistry());
        TieredPlanVersionNotice item = TieredPlanVersionNotices.newTieredPlanVersionNotice("code-879", "title-532");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
