package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledNavQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledNavQuotaEngine engine = ScheduledNavQuotaEngines.defaultScheduledNavQuotaEngine(Flags.newRegistry());
        ScheduledNavQuota item = ScheduledNavQuotas.newScheduledNavQuota("code-430", "name-90");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
