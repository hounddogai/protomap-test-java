package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationMilestoneRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        AmortizationMilestoneRequiredCategoryRule rule = new AmortizationMilestoneRequiredCategoryRule("amortization milestone needs an entry");
        AmortizationMilestone item = AmortizationMilestones.newAmortizationMilestone("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
