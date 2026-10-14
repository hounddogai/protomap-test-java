package com.acme.finance.fpna.scenario.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScenarioAllocationCodeLengthRule rule = new ScenarioAllocationCodeLengthRule(1000);
        ScenarioAllocation item = ScenarioAllocations.newScenarioAllocation("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
