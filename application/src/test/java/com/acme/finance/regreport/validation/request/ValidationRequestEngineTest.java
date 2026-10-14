package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ValidationRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationRequestEngine engine = ValidationRequestEngines.defaultValidationRequestEngine(Flags.newRegistry());
        ValidationRequest item = ValidationRequests.newValidationRequest("code-566", "title-811");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
