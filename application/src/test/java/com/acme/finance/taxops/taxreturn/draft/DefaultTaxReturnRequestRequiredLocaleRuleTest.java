package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxReturnRequestRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        DefaultTaxReturnRequestRequiredLocaleRule rule = new DefaultTaxReturnRequestRequiredLocaleRule("default tax return request needs this field");
        DefaultTaxReturnRequest item = DefaultTaxReturnRequests.newDefaultTaxReturnRequest("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
