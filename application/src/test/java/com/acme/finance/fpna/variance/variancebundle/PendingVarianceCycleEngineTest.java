package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingVarianceCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingVarianceCycleEngine engine = PendingVarianceCycleEngines.defaultPendingVarianceCycleEngine(Flags.newRegistry());
        PendingVarianceCycle item = PendingVarianceCycles.newPendingVarianceCycle("code-799", "title-323");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
