package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        HeadcountPlanTemplateCodeLengthRule rule = new HeadcountPlanTemplateCodeLengthRule(120);
        HeadcountPlanTemplate item = HeadcountPlanTemplates.newHeadcountPlanTemplate("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
