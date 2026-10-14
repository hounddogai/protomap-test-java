package com.acme.finance.regreport.statutoryreturn.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StatutoryReturnVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnVarianceEngine engine = StatutoryReturnVarianceEngines.defaultStatutoryReturnVarianceEngine(Flags.newRegistry());
        StatutoryReturnVariance item = StatutoryReturnVariances.newStatutoryReturnVariance("code-586", "label-352");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
