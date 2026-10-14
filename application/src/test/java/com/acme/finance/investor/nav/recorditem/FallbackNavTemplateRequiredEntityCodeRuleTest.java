package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackNavTemplateRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        FallbackNavTemplateRequiredEntityCodeRule rule = new FallbackNavTemplateRequiredEntityCodeRule("fallback nav template needs a value");
        FallbackNavTemplate item = FallbackNavTemplates.newFallbackNavTemplate("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
