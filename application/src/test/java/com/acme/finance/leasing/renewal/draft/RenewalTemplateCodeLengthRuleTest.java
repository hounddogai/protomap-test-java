package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RenewalTemplateCodeLengthRule rule = new RenewalTemplateCodeLengthRule(64);
        RenewalTemplate item = RenewalTemplates.newRenewalTemplate("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
