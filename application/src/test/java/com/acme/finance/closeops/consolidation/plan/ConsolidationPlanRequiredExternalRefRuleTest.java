package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationPlanRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        ConsolidationPlanRequiredExternalRefRule rule = new ConsolidationPlanRequiredExternalRefRule("consolidation plan needs an entry");
        ConsolidationPlan item = ConsolidationPlans.newConsolidationPlan("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
