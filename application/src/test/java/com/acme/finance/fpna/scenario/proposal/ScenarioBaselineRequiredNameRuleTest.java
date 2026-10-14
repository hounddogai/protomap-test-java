package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioBaselineRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScenarioBaselineRequiredNameRule rule = new ScenarioBaselineRequiredNameRule("scenario baseline needs this field");
        ScenarioBaseline item = ScenarioBaselines.newScenarioBaseline("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
