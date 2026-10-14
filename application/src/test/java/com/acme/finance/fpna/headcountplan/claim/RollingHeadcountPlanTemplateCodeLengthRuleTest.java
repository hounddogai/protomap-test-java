package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingHeadcountPlanTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingHeadcountPlanTemplateCodeLengthRule rule = new RollingHeadcountPlanTemplateCodeLengthRule(16);
        RollingHeadcountPlanTemplate item = RollingHeadcountPlanTemplates.newRollingHeadcountPlanTemplate("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
