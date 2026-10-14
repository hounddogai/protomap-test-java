package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScenarioBudgetRequiredCodeRule rule = new ScenarioBudgetRequiredCodeRule("scenario budget needs an entry");
        ScenarioBudget item = ScenarioBudgets.newScenarioBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
