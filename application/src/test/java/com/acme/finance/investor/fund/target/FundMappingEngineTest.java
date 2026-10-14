package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundMappingEngine engine = FundMappingEngines.defaultFundMappingEngine();
        FundMapping item = FundMappings.newFundMapping("code-390", "label-448");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
