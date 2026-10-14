package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanTemplateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        HeadcountPlanTemplateNameLengthRule rule = new HeadcountPlanTemplateNameLengthRule(120);
        HeadcountPlanTemplate item = HeadcountPlanTemplates.newHeadcountPlanTemplate("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
