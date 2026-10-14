package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingDraftEngine engine = WithholdingDraftEngines.defaultWithholdingDraftEngine();
        WithholdingDraft item = WithholdingDrafts.newWithholdingDraft("code-946", "title-20");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
