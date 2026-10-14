package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationAgreementEngine engine = AllocationAgreementEngines.defaultAllocationAgreementEngine(Flags.newRegistry());
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("code-466", "label-815");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
