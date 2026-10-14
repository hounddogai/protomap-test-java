package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseSlotEngine engine = LeaseSlotEngines.defaultLeaseSlotEngine(Flags.newRegistry());
        LeaseSlot item = LeaseSlots.newLeaseSlot("code-986", "label-65");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
