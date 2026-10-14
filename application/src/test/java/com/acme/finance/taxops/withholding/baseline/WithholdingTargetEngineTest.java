package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WithholdingTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingTargetEngine engine = WithholdingTargetEngines.defaultWithholdingTargetEngine(Flags.newRegistry());
        WithholdingTarget item = WithholdingTargets.newWithholdingTarget("code-906", "name-30");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
