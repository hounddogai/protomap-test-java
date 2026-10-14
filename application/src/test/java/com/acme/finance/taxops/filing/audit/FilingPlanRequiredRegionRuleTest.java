package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingPlanRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        FilingPlanRequiredRegionRule rule = new FilingPlanRequiredRegionRule("filing plan needs a value");
        FilingPlan item = FilingPlans.newFilingPlan("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
