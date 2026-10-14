package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationClaimEngine engine = AllocationClaimEngines.defaultAllocationClaimEngine(Flags.newRegistry());
        AllocationClaim item = AllocationClaims.newAllocationClaim("code-796", "label-579");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
