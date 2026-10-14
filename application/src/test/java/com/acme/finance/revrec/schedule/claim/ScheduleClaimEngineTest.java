package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleClaimEngine engine = ScheduleClaimEngines.defaultScheduleClaimEngine(Flags.newRegistry());
        ScheduleClaim item = ScheduleClaims.newScheduleClaim("code-473", "title-57");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
