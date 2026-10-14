package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachScoreRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PolicyBreachScoreRequiredNameRule rule = new PolicyBreachScoreRequiredNameRule("policy breach score needs a value");
        PolicyBreachScore item = PolicyBreachScores.newPolicyBreachScore("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
