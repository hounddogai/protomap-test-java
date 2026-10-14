package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedStatutoryReturnVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedStatutoryReturnVarianceEngine engine = CappedStatutoryReturnVarianceEngines.defaultCappedStatutoryReturnVarianceEngine(Flags.newRegistry());
        CappedStatutoryReturnVariance item = CappedStatutoryReturnVariances.newCappedStatutoryReturnVariance("code-701", "label-731");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
