package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundThresholdEngine engine = FundThresholdEngines.defaultFundThresholdEngine();
        FundThreshold item = FundThresholds.newFundThreshold("code-456", "title-638");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
