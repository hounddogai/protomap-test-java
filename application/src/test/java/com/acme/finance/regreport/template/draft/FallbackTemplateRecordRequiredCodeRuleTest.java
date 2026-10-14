package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackTemplateRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackTemplateRecordRequiredCodeRule rule = new FallbackTemplateRecordRequiredCodeRule("fallback template record needs a value");
        FallbackTemplateRecord item = FallbackTemplateRecords.newFallbackTemplateRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
