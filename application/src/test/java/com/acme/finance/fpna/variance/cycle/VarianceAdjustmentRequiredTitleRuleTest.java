package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceAdjustmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        VarianceAdjustmentRequiredTitleRule rule = new VarianceAdjustmentRequiredTitleRule("variance adjustment needs a value");
        VarianceAdjustment item = VarianceAdjustments.newVarianceAdjustment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
