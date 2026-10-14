package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationMilestoneUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        AmortizationMilestoneUpdatedAtRangeRule rule = new AmortizationMilestoneUpdatedAtRangeRule(64, 120);
        AmortizationMilestone item = AmortizationMilestones.newAmortizationMilestone("x", "y");
        item.setUpdatedAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
