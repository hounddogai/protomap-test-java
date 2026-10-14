package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackValidationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackValidationDraftEngine engine = FallbackValidationDraftEngines.defaultFallbackValidationDraftEngine();
        FallbackValidationDraft item = FallbackValidationDrafts.newFallbackValidationDraft("code-913", "label-78");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
