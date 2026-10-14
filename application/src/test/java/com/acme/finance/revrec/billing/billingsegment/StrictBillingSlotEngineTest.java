package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictBillingSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictBillingSlotEngine engine = StrictBillingSlotEngines.defaultStrictBillingSlotEngine(Flags.newRegistry());
        StrictBillingSlot item = StrictBillingSlots.newStrictBillingSlot("code-85", "title-103");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
