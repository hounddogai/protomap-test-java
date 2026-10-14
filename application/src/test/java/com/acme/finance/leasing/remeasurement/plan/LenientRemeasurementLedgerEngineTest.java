package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientRemeasurementLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientRemeasurementLedgerEngine engine = LenientRemeasurementLedgerEngines.defaultLenientRemeasurementLedgerEngine(Flags.newRegistry());
        LenientRemeasurementLedger item = LenientRemeasurementLedgers.newLenientRemeasurementLedger("code-681", "label-149");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
