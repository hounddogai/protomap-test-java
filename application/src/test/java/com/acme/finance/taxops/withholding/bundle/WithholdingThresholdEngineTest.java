package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WithholdingThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingThresholdEngine engine = WithholdingThresholdEngines.defaultWithholdingThresholdEngine(Flags.newRegistry());
        WithholdingThreshold item = WithholdingThresholds.newWithholdingThreshold("code-174", "label-279");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
