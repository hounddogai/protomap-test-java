package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ConsolidationPlanRequiredCodeRule rule = new ConsolidationPlanRequiredCodeRule("consolidation plan needs an entry");
        ConsolidationPlan item = ConsolidationPlans.newConsolidationPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
