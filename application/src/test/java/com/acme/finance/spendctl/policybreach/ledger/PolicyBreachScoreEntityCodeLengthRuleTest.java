package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachScoreEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        PolicyBreachScoreEntityCodeLengthRule rule = new PolicyBreachScoreEntityCodeLengthRule(80);
        PolicyBreachScore item = PolicyBreachScores.newPolicyBreachScore("x", "y");
        item.setEntityCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
