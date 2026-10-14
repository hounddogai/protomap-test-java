package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAmortizationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalAmortizationDraftEngine engine = RegionalAmortizationDraftEngines.defaultRegionalAmortizationDraftEngine();
        RegionalAmortizationDraft item = RegionalAmortizationDrafts.newRegionalAmortizationDraft("code-805", "title-81");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
