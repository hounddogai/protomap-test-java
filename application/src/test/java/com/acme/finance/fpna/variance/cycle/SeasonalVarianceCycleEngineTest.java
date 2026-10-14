package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalVarianceCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalVarianceCycleEngine engine = SeasonalVarianceCycleEngines.defaultSeasonalVarianceCycleEngine(Flags.newRegistry());
        SeasonalVarianceCycle item = SeasonalVarianceCycles.newSeasonalVarianceCycle("code-881", "name-791");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
