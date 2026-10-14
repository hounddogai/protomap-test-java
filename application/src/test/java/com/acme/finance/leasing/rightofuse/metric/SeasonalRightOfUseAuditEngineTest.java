package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalRightOfUseAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalRightOfUseAuditEngine engine = SeasonalRightOfUseAuditEngines.defaultSeasonalRightOfUseAuditEngine(Flags.newRegistry());
        SeasonalRightOfUseAudit item = SeasonalRightOfUseAudits.newSeasonalRightOfUseAudit("code-807", "label-623");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
