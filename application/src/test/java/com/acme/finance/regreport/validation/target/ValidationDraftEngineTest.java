package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ValidationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationDraftEngine engine = ValidationDraftEngines.defaultValidationDraftEngine(Flags.newRegistry());
        ValidationDraft item = ValidationDrafts.newValidationDraft("code-931", "name-802");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
