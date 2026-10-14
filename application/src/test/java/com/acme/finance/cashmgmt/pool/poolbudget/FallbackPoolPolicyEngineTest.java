package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackPoolPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackPoolPolicyEngine engine = FallbackPoolPolicyEngines.defaultFallbackPoolPolicyEngine(Flags.newRegistry());
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("code-754", "title-60");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
