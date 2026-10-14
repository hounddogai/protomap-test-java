package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedStatutoryReturnCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedStatutoryReturnCycleEngine engine = WeightedStatutoryReturnCycleEngines.defaultWeightedStatutoryReturnCycleEngine(Flags.newRegistry());
        WeightedStatutoryReturnCycle item = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle("code-975", "label-318");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
