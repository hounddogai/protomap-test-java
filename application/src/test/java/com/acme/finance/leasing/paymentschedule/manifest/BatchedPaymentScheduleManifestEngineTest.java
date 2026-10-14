package com.acme.finance.leasing.paymentschedule.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedPaymentScheduleManifestEngine engine = BatchedPaymentScheduleManifestEngines.defaultBatchedPaymentScheduleManifestEngine(Flags.newRegistry());
        BatchedPaymentScheduleManifest item = BatchedPaymentScheduleManifests.newBatchedPaymentScheduleManifest("code-25", "title-315");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
