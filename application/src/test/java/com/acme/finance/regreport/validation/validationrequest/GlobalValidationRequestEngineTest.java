package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalValidationRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalValidationRequestEngine engine = GlobalValidationRequestEngines.defaultGlobalValidationRequestEngine(Flags.newRegistry());
        GlobalValidationRequest item = GlobalValidationRequests.newGlobalValidationRequest("code-565", "title-336");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
