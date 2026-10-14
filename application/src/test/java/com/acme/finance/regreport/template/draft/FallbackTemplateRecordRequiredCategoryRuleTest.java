package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackTemplateRecordRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        FallbackTemplateRecordRequiredCategoryRule rule = new FallbackTemplateRecordRequiredCategoryRule("fallback template record needs an entry");
        FallbackTemplateRecord item = FallbackTemplateRecords.newFallbackTemplateRecord("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
