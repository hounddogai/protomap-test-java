package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateDigestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TemplateDigestRequiredNameRule rule = new TemplateDigestRequiredNameRule("template digest needs an entry");
        TemplateDigest item = TemplateDigests.newTemplateDigest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
