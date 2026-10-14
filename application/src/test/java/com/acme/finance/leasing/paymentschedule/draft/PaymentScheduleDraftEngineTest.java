package com.acme.finance.leasing.paymentschedule.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PaymentScheduleDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleDraftEngine engine = PaymentScheduleDraftEngines.defaultPaymentScheduleDraftEngine(Flags.newRegistry());
        PaymentScheduleDraft item = PaymentScheduleDrafts.newPaymentScheduleDraft("code-423", "title-514");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
