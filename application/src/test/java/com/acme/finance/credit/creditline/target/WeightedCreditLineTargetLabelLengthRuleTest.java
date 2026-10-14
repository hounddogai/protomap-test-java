package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedCreditLineTargetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedCreditLineTargetLabelLengthRule rule = new WeightedCreditLineTargetLabelLengthRule(80);
        WeightedCreditLineTarget item = WeightedCreditLineTargets.newWeightedCreditLineTarget("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
