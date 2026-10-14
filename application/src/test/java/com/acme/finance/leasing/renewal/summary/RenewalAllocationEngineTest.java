package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RenewalAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalAllocationEngine engine = RenewalAllocationEngines.defaultRenewalAllocationEngine(Flags.newRegistry());
        RenewalAllocation item = RenewalAllocations.newRenewalAllocation("code-601", "title-961");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
