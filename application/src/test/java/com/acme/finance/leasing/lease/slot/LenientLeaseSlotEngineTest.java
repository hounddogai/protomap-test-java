package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientLeaseSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientLeaseSlotEngine engine = LenientLeaseSlotEngines.defaultLenientLeaseSlotEngine();
        LenientLeaseSlot item = LenientLeaseSlots.newLenientLeaseSlot("code-535", "title-718");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
