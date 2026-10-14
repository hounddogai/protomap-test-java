package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientWithholdingPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientWithholdingPlanEngine engine = LenientWithholdingPlanEngines.defaultLenientWithholdingPlanEngine(Flags.newRegistry());
        LenientWithholdingPlan item = LenientWithholdingPlans.newLenientWithholdingPlan("code-388", "name-339");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
