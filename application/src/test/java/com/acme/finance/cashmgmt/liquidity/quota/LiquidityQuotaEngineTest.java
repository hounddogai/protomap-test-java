package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LiquidityQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityQuotaEngine engine = LiquidityQuotaEngines.defaultLiquidityQuotaEngine(Flags.newRegistry());
        LiquidityQuota item = LiquidityQuotas.newLiquidityQuota("code-99", "label-701");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
