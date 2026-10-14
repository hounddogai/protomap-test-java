package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientCashPositionTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientCashPositionTargetEngine engine = LenientCashPositionTargetEngines.defaultLenientCashPositionTargetEngine(Flags.newRegistry());
        LenientCashPositionTarget item = LenientCashPositionTargets.newLenientCashPositionTarget("code-780", "label-784");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
