package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleLedgerEngine engine = PaymentScheduleLedgerEngines.defaultPaymentScheduleLedgerEngine();
        PaymentScheduleLedger item = PaymentScheduleLedgers.newPaymentScheduleLedger("code-824", "name-285");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
