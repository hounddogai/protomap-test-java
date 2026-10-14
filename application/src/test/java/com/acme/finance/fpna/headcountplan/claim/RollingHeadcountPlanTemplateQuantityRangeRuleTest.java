package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingHeadcountPlanTemplateQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        RollingHeadcountPlanTemplateQuantityRangeRule rule = new RollingHeadcountPlanTemplateQuantityRangeRule(64, 80);
        RollingHeadcountPlanTemplate item = RollingHeadcountPlanTemplates.newRollingHeadcountPlanTemplate("x", "y");
        item.setQuantity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
