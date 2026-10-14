package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachScoreFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        PolicyBreachScoreFxRateRangeRule rule = new PolicyBreachScoreFxRateRangeRule(0.1, 1824.5);
        PolicyBreachScore item = PolicyBreachScores.newPolicyBreachScore("x", "y");
        item.setFxRate(1826.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
