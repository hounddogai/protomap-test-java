package com.acme.finance.regreport.statutoryreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StatutoryReturnTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnTargetEngine engine = StatutoryReturnTargetEngines.defaultStatutoryReturnTargetEngine(Flags.newRegistry());
        StatutoryReturnTarget item = StatutoryReturnTargets.newStatutoryReturnTarget("code-642", "title-587");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
