package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateClaimTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TemplateClaimTitleLengthRule rule = new TemplateClaimTitleLengthRule(32);
        TemplateClaim item = TemplateClaims.newTemplateClaim("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
