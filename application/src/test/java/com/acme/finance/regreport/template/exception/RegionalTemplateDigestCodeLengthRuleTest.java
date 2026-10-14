package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalTemplateDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalTemplateDigestCodeLengthRule rule = new RegionalTemplateDigestCodeLengthRule(16);
        RegionalTemplateDigest item = RegionalTemplateDigests.newRegionalTemplateDigest("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
