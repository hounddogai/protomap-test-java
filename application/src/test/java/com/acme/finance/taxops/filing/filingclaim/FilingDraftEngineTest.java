package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingDraftEngine engine = FilingDraftEngines.defaultFilingDraftEngine();
        FilingDraft item = FilingDrafts.newFilingDraft("code-551", "label-123");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
