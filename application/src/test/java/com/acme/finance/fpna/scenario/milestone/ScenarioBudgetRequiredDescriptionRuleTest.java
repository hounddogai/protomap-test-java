package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioBudgetRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        ScenarioBudgetRequiredDescriptionRule rule = new ScenarioBudgetRequiredDescriptionRule("scenario budget needs a value");
        ScenarioBudget item = ScenarioBudgets.newScenarioBudget("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
