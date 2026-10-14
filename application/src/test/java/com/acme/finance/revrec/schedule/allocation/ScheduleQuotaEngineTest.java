package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleQuotaEngine engine = ScheduleQuotaEngines.defaultScheduleQuotaEngine(Flags.newRegistry());
        ScheduleQuota item = ScheduleQuotas.newScheduleQuota("code-221", "title-663");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
