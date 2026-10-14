package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalTemplateDigestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalTemplateDigestRequiredNameRule rule = new RegionalTemplateDigestRequiredNameRule("regional template digest needs a value");
        RegionalTemplateDigest item = RegionalTemplateDigests.newRegionalTemplateDigest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
