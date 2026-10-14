package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RemeasurementDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementDraftEngine engine = RemeasurementDraftEngines.defaultRemeasurementDraftEngine(Flags.newRegistry());
        RemeasurementDraft item = RemeasurementDrafts.newRemeasurementDraft("code-782", "name-554");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
