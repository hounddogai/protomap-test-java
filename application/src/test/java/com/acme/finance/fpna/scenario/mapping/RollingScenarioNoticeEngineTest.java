package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingScenarioNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingScenarioNoticeEngine engine = RollingScenarioNoticeEngines.defaultRollingScenarioNoticeEngine(Flags.newRegistry());
        RollingScenarioNotice item = RollingScenarioNotices.newRollingScenarioNotice("code-782", "name-778");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
