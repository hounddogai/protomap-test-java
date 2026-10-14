package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateClaimRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        TemplateClaimRequiredPhoneRule rule = new TemplateClaimRequiredPhoneRule("template claim needs an entry");
        TemplateClaim item = TemplateClaims.newTemplateClaim("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
