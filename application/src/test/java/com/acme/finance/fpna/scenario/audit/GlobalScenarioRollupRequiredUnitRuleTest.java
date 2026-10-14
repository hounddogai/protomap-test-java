package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalScenarioRollupRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        GlobalScenarioRollupRequiredUnitRule rule = new GlobalScenarioRollupRequiredUnitRule("global scenario rollup needs a value");
        GlobalScenarioRollup item = GlobalScenarioRollups.newGlobalScenarioRollup("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
