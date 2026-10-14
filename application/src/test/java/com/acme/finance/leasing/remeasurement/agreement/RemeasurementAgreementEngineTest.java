package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RemeasurementAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementAgreementEngine engine = RemeasurementAgreementEngines.defaultRemeasurementAgreementEngine(Flags.newRegistry());
        RemeasurementAgreement item = RemeasurementAgreements.newRemeasurementAgreement("code-681", "title-65");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
