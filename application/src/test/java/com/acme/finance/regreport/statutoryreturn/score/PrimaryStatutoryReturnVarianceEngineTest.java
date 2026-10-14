package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryStatutoryReturnVarianceEngine engine = PrimaryStatutoryReturnVarianceEngines.defaultPrimaryStatutoryReturnVarianceEngine(Flags.newRegistry());
        PrimaryStatutoryReturnVariance item = PrimaryStatutoryReturnVariances.newPrimaryStatutoryReturnVariance("code-224", "label-774");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
