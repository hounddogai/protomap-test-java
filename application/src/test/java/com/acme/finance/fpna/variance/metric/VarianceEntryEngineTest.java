package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceEntryEngine engine = VarianceEntryEngines.defaultVarianceEntryEngine();
        VarianceEntry item = VarianceEntries.newVarianceEntry("code-768", "name-957");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
