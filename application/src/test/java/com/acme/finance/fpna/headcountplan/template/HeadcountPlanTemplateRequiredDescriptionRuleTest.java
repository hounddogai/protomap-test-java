package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanTemplateRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        HeadcountPlanTemplateRequiredDescriptionRule rule = new HeadcountPlanTemplateRequiredDescriptionRule("headcount plan template needs a value");
        HeadcountPlanTemplate item = HeadcountPlanTemplates.newHeadcountPlanTemplate("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
