package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ValidationMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationMilestoneEngine engine = ValidationMilestoneEngines.defaultValidationMilestoneEngine(Flags.newRegistry());
        ValidationMilestone item = ValidationMilestones.newValidationMilestone("code-7", "name-691");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
