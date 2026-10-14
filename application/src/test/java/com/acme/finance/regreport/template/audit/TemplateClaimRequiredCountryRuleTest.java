package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateClaimRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        TemplateClaimRequiredCountryRule rule = new TemplateClaimRequiredCountryRule("template claim needs a value");
        TemplateClaim item = TemplateClaims.newTemplateClaim("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
