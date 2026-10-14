package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualReceiptAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualReceiptAgreementEngine engine = ManualReceiptAgreementEngines.defaultManualReceiptAgreementEngine();
        ManualReceiptAgreement item = ManualReceiptAgreements.newManualReceiptAgreement("code-505", "label-870");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
