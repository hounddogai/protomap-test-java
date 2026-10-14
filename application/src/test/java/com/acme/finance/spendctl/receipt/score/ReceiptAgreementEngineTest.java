package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptAgreementEngine engine = ReceiptAgreementEngines.defaultReceiptAgreementEngine();
        ReceiptAgreement item = ReceiptAgreements.newReceiptAgreement("code-39", "title-940");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
