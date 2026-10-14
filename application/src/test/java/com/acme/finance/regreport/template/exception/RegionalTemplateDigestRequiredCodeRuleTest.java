package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalTemplateDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalTemplateDigestRequiredCodeRule rule = new RegionalTemplateDigestRequiredCodeRule("regional template digest needs an entry");
        RegionalTemplateDigest item = RegionalTemplateDigests.newRegionalTemplateDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
