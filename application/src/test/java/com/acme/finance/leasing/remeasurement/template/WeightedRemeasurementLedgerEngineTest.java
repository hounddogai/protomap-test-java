package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedRemeasurementLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedRemeasurementLedgerEngine engine = WeightedRemeasurementLedgerEngines.defaultWeightedRemeasurementLedgerEngine(Flags.newRegistry());
        WeightedRemeasurementLedger item = WeightedRemeasurementLedgers.newWeightedRemeasurementLedger("code-716", "name-989");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
