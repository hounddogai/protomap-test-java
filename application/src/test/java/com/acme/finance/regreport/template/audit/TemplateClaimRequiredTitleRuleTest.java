package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateClaimRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TemplateClaimRequiredTitleRule rule = new TemplateClaimRequiredTitleRule("template claim needs this field");
        TemplateClaim item = TemplateClaims.newTemplateClaim("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
