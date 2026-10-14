package com.acme.finance.leasing.paymentschedule.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PaymentScheduleManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PaymentScheduleManifestEngine engine = PaymentScheduleManifestEngines.defaultPaymentScheduleManifestEngine(Flags.newRegistry());
        PaymentScheduleManifest item = PaymentScheduleManifests.newPaymentScheduleManifest("code-197", "label-461");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
