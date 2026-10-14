package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFundBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyFundBaselineEngine engine = LegacyFundBaselineEngines.defaultLegacyFundBaselineEngine();
        LegacyFundBaseline item = LegacyFundBaselines.newLegacyFundBaseline("code-267", "title-227");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
