package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxReturnRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultTaxReturnRequestRequiredCodeRule rule = new DefaultTaxReturnRequestRequiredCodeRule("default tax return request needs an entry");
        DefaultTaxReturnRequest item = DefaultTaxReturnRequests.newDefaultTaxReturnRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
