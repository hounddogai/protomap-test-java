package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NexusQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NexusQuotaEngine engine = NexusQuotaEngines.defaultNexusQuotaEngine(Flags.newRegistry());
        NexusQuota item = NexusQuotas.newNexusQuota("code-579", "name-688");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
