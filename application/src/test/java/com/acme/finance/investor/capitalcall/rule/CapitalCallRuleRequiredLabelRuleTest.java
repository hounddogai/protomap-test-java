package com.acme.finance.investor.capitalcall.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallRuleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CapitalCallRuleRequiredLabelRule rule = new CapitalCallRuleRequiredLabelRule("capital call rule needs a value");
        CapitalCallRule item = CapitalCallRules.newCapitalCallRule("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
