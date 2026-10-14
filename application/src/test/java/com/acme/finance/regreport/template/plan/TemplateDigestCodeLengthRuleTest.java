package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateDigestCodeLengthRule rule = new TemplateDigestCodeLengthRule(1000);
        TemplateDigest item = TemplateDigests.newTemplateDigest("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
