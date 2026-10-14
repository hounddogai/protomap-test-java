package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScenarioBudgetCodeLengthRule rule = new ScenarioBudgetCodeLengthRule(255);
        ScenarioBudget item = ScenarioBudgets.newScenarioBudget("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
