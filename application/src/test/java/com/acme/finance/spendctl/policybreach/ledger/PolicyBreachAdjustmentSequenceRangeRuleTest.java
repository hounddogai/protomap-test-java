package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachAdjustmentSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        PolicyBreachAdjustmentSequenceRangeRule rule = new PolicyBreachAdjustmentSequenceRangeRule(32, 1000);
        PolicyBreachAdjustment item = PolicyBreachAdjustments.newPolicyBreachAdjustment("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
