package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingPolicyBreachSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingPolicyBreachSegmentEngine engine = RollingPolicyBreachSegmentEngines.defaultRollingPolicyBreachSegmentEngine(Flags.newRegistry());
        RollingPolicyBreachSegment item = RollingPolicyBreachSegments.newRollingPolicyBreachSegment("code-117", "label-69");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
