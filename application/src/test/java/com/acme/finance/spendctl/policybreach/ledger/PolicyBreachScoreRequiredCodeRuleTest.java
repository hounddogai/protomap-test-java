package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PolicyBreachScoreRequiredCodeRule rule = new PolicyBreachScoreRequiredCodeRule("policy breach score needs a value");
        PolicyBreachScore item = PolicyBreachScores.newPolicyBreachScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
