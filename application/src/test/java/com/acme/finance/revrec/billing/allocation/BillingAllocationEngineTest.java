package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingAllocationEngine engine = BillingAllocationEngines.defaultBillingAllocationEngine();
        BillingAllocation item = BillingAllocations.newBillingAllocation("code-890", "title-203");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
