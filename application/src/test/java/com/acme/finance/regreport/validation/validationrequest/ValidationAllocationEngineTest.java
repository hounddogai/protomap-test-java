package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ValidationAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationAllocationEngine engine = ValidationAllocationEngines.defaultValidationAllocationEngine(Flags.newRegistry());
        ValidationAllocation item = ValidationAllocations.newValidationAllocation("code-833", "label-791");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
