package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateClaimPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        TemplateClaimPhoneLengthRule rule = new TemplateClaimPhoneLengthRule(80);
        TemplateClaim item = TemplateClaims.newTemplateClaim("x", "y");
        item.setPhone("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
