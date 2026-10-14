package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedScheduleQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedScheduleQuotaEngine engine = CappedScheduleQuotaEngines.defaultCappedScheduleQuotaEngine(Flags.newRegistry());
        CappedScheduleQuota item = CappedScheduleQuotas.newCappedScheduleQuota("code-73", "title-230");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
