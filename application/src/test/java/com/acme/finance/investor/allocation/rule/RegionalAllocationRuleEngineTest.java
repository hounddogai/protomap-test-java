package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAllocationRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalAllocationRuleEngine engine = RegionalAllocationRuleEngines.defaultRegionalAllocationRuleEngine();
        RegionalAllocationRule item = RegionalAllocationRules.newRegionalAllocationRule("code-783", "name-12");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
