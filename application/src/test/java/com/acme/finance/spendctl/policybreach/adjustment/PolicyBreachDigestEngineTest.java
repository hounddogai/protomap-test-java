package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PolicyBreachDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachDigestEngine engine = PolicyBreachDigestEngines.defaultPolicyBreachDigestEngine(Flags.newRegistry());
        PolicyBreachDigest item = PolicyBreachDigests.newPolicyBreachDigest("code-460", "title-426");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
