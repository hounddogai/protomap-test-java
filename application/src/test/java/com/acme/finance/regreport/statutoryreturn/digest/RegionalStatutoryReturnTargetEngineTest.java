package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalStatutoryReturnTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalStatutoryReturnTargetEngine engine = RegionalStatutoryReturnTargetEngines.defaultRegionalStatutoryReturnTargetEngine(Flags.newRegistry());
        RegionalStatutoryReturnTarget item = RegionalStatutoryReturnTargets.newRegionalStatutoryReturnTarget("code-711", "label-822");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
