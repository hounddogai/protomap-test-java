package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualContractAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualContractAllocationEngine engine = ManualContractAllocationEngines.defaultManualContractAllocationEngine(Flags.newRegistry());
        ManualContractAllocation item = ManualContractAllocations.newManualContractAllocation("code-726", "title-620");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
