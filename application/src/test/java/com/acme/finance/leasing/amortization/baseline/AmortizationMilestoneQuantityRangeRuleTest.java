package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationMilestoneQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        AmortizationMilestoneQuantityRangeRule rule = new AmortizationMilestoneQuantityRangeRule(64, 80);
        AmortizationMilestone item = AmortizationMilestones.newAmortizationMilestone("x", "y");
        item.setQuantity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
