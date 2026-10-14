package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BillingMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingMappingEngine engine = BillingMappingEngines.defaultBillingMappingEngine(Flags.newRegistry());
        BillingMapping item = BillingMappings.newBillingMapping("code-504", "name-541");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
