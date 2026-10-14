package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingPlanMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        FilingPlanMaximumRangeRule rule = new FilingPlanMaximumRangeRule(0.6, 3926.7);
        FilingPlan item = FilingPlans.newFilingPlan("x", "y");
        item.setMaximum(3928.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
