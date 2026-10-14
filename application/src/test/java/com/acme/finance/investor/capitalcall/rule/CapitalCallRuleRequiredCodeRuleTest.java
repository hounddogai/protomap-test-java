package com.acme.finance.investor.capitalcall.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CapitalCallRuleRequiredCodeRule rule = new CapitalCallRuleRequiredCodeRule("capital call rule needs this field");
        CapitalCallRule item = CapitalCallRules.newCapitalCallRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
