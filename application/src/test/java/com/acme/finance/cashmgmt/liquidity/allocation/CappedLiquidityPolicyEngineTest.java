package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedLiquidityPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedLiquidityPolicyEngine engine = CappedLiquidityPolicyEngines.defaultCappedLiquidityPolicyEngine(Flags.newRegistry());
        CappedLiquidityPolicy item = CappedLiquidityPolicies.newCappedLiquidityPolicy("code-42", "label-686");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
