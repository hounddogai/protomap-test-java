package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationMilestoneRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AmortizationMilestoneRequiredLabelRule rule = new AmortizationMilestoneRequiredLabelRule("amortization milestone needs an entry");
        AmortizationMilestone item = AmortizationMilestones.newAmortizationMilestone("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
