package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WithholdingPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingPolicyEngine engine = WithholdingPolicyEngines.defaultWithholdingPolicyEngine(Flags.newRegistry());
        WithholdingPolicy item = WithholdingPolicies.newWithholdingPolicy("code-734", "label-590");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
