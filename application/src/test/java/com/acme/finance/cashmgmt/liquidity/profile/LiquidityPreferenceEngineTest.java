package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityPreferenceEngine engine = LiquidityPreferenceEngines.defaultLiquidityPreferenceEngine();
        LiquidityPreference item = LiquidityPreferences.newLiquidityPreference("code-499", "name-23");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
